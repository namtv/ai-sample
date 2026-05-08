package com.example.employee.service;

import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class MessageService {

    private final ResourceBundleMessageSource messageSource;

    public MessageService() {
        this.messageSource = new ResourceBundleMessageSource();
        this.messageSource.setBasename("messages");
        this.messageSource.setDefaultEncoding("UTF-8");
    }

    public String getMessage(String key) {
        return getMessage(key, null, Locale.ENGLISH);
    }

    public String getMessage(String key, Locale locale) {
        return getMessage(key, null, locale);
    }

    public String getMessage(String key, Object[] args) {
        return getMessage(key, args, Locale.ENGLISH);
    }

    public String getMessage(String key, Object[] args, Locale locale) {
        try {
            return messageSource.getMessage(key, args, locale);
        } catch (Exception e) {
            return key;
        }
    }

    public String getMessageVi(String key) {
        return getMessage(key, null, new Locale("vi", "VN"));
    }

    public String getMessageVi(String key, Object[] args) {
        return getMessage(key, args, new Locale("vi", "VN"));
    }

    public String getMessageEn(String key) {
        return getMessage(key, Locale.ENGLISH);
    }

    public String getMessageEn(String key, Object[] args) {
        return getMessage(key, args, Locale.ENGLISH);
    }
}

