# BFHL API Test Script for Windows PowerShell
# Usage: .\test-api.ps1
# Or with URL: .\test-api.ps1 -BaseUrl "https://your-api-url.com"

param(
    [string]$BaseUrl = "http://localhost:8080"
)

# Color functions
function Write-Success {
    param([string]$message)
    Write-Host "✓ $message" -ForegroundColor Green
}

function Write-Error-Custom {
    param([string]$message)
    Write-Host "✗ $message" -ForegroundColor Red
}

function Write-Info {
    param([string]$message)
    Write-Host "=== $message ===" -ForegroundColor Blue
}

function Write-Json {
    param($JsonObject)
    Write-Host ($JsonObject | ConvertTo-Json -Depth 10) -ForegroundColor White
}

# Headers for API calls
$headers = @{
    "Content-Type" = "application/json"
}

Write-Host ""
Write-Info "BFHL API Test Suite"
Write-Host "Testing API at: $BaseUrl"
Write-Host ""

# Test Health Endpoint
Write-Info "Testing Health Endpoint"
try {
    $healthResponse = Invoke-WebRequest -Uri "$BaseUrl/bfhl/health" -Method Get -Headers $headers -ErrorAction Stop
    Write-Success "Health Check Passed"
    Write-Host "  Response: $($healthResponse.Content)"
} catch {
    Write-Error-Custom "Health Check Failed"
    Write-Host "  Error: $($_.Exception.Message)"
}
Write-Host ""

# Example A Test
Write-Info "Example A: Mixed Data"
$exampleA = @{
    data = @("a", "1", "334", "4", "R", "$")
}
$jsonA = $exampleA | ConvertTo-Json
Write-Host "Request: $jsonA"

try {
    $responseA = Invoke-WebRequest -Uri "$BaseUrl/bfhl" -Method Post -Headers $headers -Body $jsonA -ErrorAction Stop
    Write-Success "Request Successful (Status: $($responseA.StatusCode))"
    Write-Host "Response:"
    Write-Json ($responseA.Content | ConvertFrom-Json)
} catch {
    Write-Error-Custom "Request Failed"
    Write-Host "  Error: $($_.Exception.Message)"
}
Write-Host ""

# Example B Test
Write-Info "Example B: Multiple Special Characters"
$exampleB = @{
    data = @("2", "a", "y", "4", "&", "-", "*", "5", "92", "b")
}
$jsonB = $exampleB | ConvertTo-Json
Write-Host "Request: $jsonB"

try {
    $responseB = Invoke-WebRequest -Uri "$BaseUrl/bfhl" -Method Post -Headers $headers -Body $jsonB -ErrorAction Stop
    Write-Success "Request Successful (Status: $($responseB.StatusCode))"
    Write-Host "Response:"
    Write-Json ($responseB.Content | ConvertFrom-Json)
} catch {
    Write-Error-Custom "Request Failed"
    Write-Host "  Error: $($_.Exception.Message)"
}
Write-Host ""

# Example C Test
Write-Info "Example C: Only Strings"
$exampleC = @{
    data = @("A", "ABCD", "DOE")
}
$jsonC = $exampleC | ConvertTo-Json
Write-Host "Request: $jsonC"

try {
    $responseC = Invoke-WebRequest -Uri "$BaseUrl/bfhl" -Method Post -Headers $headers -Body $jsonC -ErrorAction Stop
    Write-Success "Request Successful (Status: $($responseC.StatusCode))"
    Write-Host "Response:"
    Write-Json ($responseC.Content | ConvertFrom-Json)
} catch {
    Write-Error-Custom "Request Failed"
    Write-Host "  Error: $($_.Exception.Message)"
}
Write-Host ""

Write-Info "Test Suite Complete"
Write-Host "If all tests passed above, your API is working correctly!"
