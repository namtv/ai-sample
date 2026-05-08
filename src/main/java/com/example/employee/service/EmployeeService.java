package com.example.employee.service;

import com.example.employee.exception.EmailAlreadyExistsException;
import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }

    public Page<Employee> findAllWithPaging(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Optional<Employee> findById(Long id) {
        return repository.findById(id);
    }

    public Employee save(Employee employee) {
        // Validate email không bị duplicate khi create (id = null)
        if (employee.getId() == null) {
            if (repository.findByEmail(employee.getEmail()).isPresent()) {
                throw new EmailAlreadyExistsException("Email '" + employee.getEmail() + "' đã tồn tại trong hệ thống");
            }
        } else {
            // Khi update, kiểm tra email có bị duplicate với employee khác không
            Optional<Employee> existingByEmail = repository.findByEmail(employee.getEmail());
            if (existingByEmail.isPresent() && !existingByEmail.get().getId().equals(employee.getId())) {
                throw new EmailAlreadyExistsException("Email '" + employee.getEmail() + "' đã được sử dụng bởi employee khác");
            }
        }
        return repository.save(employee);
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee với id " + id + " không tồn tại");
        }
        repository.deleteById(id);
    }

    public Employee update(Long id, Employee updateData) {
        Employee existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee với id " + id + " không tồn tại"));

        // Validate email khi update
        if (!existing.getEmail().equals(updateData.getEmail())) {
            if (repository.findByEmail(updateData.getEmail()).isPresent()) {
                throw new EmailAlreadyExistsException("Email '" + updateData.getEmail() + "' đã được sử dụng bởi employee khác");
            }
        }

        existing.setFirstName(updateData.getFirstName());
        existing.setLastName(updateData.getLastName());
        existing.setEmail(updateData.getEmail());
        existing.setPosition(updateData.getPosition());
        existing.setSalary(updateData.getSalary());

        return repository.save(existing);
    }
}
