$zipUrl = "https://services.gradle.org/distributions/gradle-8.4.1-bin.zip"
$zipPath = "$PSScriptRoot\..\gradle\wrapper\gradle-8.4.1-bin.zip"
$extractPath = "$PSScriptRoot\..\gradle\wrapper"
$jarPath = "$extractPath\gradle-wrapper.jar"

# Ensure wrapper directory exists
New-Item -ItemType Directory -Path $extractPath -Force

# Download ZIP
Invoke-WebRequest -Uri $zipUrl -OutFile $zipPath

# Extract ZIP
Expand-Archive -Path $zipPath -DestinationPath $extractPath

# Move JAR to correct location
$extractedJar = "$extractPath\gradle-8.4.1\lib\gradle-wrapper.jar"
if (Test-Path $extractedJar) {
    Move-Item $extractedJar $jarPath
}

# Clean up
Remove-Item $zipPath -Force
Remove-Item "$extractPath\gradle-8.4.1" -Recurse -Force
