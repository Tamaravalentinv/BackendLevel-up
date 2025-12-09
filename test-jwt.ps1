# JWT Testing Script for Electronica API (PowerShell)
# This script tests all JWT endpoints

$API_URL = "http://localhost:8080"
$adminToken = ""
$userToken = ""

Write-Host "=== Electronica API - JWT Testing ===" -ForegroundColor Cyan
Write-Host ""

# 1. Register Admin User
Write-Host "1. Testing User Registration (Admin)" -ForegroundColor Cyan
$registerJson = @{
    username = "admin_user"
    email = "admin@example.com"
    password = "Admin123!"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "$API_URL/api/v1/auth/register" `
        -Method POST `
        -Headers @{"Content-Type"="application/json"} `
        -Body $registerJson -ErrorAction SilentlyContinue
    
    $responseData = $response.Content | ConvertFrom-Json
    $adminToken = $responseData.token
    
    Write-Host "Response: $(($response.Content | ConvertFrom-Json) | ConvertTo-Json -Depth 3)" -ForegroundColor Yellow
    Write-Host "✓ Admin Token: $($adminToken.Substring(0, [Math]::Min(50, $adminToken.Length)))..." -ForegroundColor Green
} catch {
    Write-Host "Error: $_" -ForegroundColor Red
}
Write-Host ""

# 2. Register Regular User
Write-Host "2. Testing User Registration (Regular User)" -ForegroundColor Cyan
$registerUserJson = @{
    username = "regular_user"
    email = "user@example.com"
    password = "User123!"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "$API_URL/api/v1/auth/register" `
        -Method POST `
        -Headers @{"Content-Type"="application/json"} `
        -Body $registerUserJson -ErrorAction SilentlyContinue
    
    $responseData = $response.Content | ConvertFrom-Json
    $userToken = $responseData.token
    
    Write-Host "Response: $(($response.Content | ConvertFrom-Json) | ConvertTo-Json -Depth 3)" -ForegroundColor Yellow
    Write-Host "✓ User Token: $($userToken.Substring(0, [Math]::Min(50, $userToken.Length)))..." -ForegroundColor Green
} catch {
    Write-Host "Error: $_" -ForegroundColor Red
}
Write-Host ""

# 3. Login Test
Write-Host "3. Testing Login" -ForegroundColor Cyan
$loginJson = @{
    username = "admin_user"
    password = "Admin123!"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "$API_URL/api/v1/auth/login" `
        -Method POST `
        -Headers @{"Content-Type"="application/json"} `
        -Body $loginJson
    
    Write-Host "Response: $(($response.Content | ConvertFrom-Json) | ConvertTo-Json -Depth 3)" -ForegroundColor Yellow
    Write-Host "✓ Login successful" -ForegroundColor Green
} catch {
    Write-Host "Error: $_" -ForegroundColor Red
}
Write-Host ""

# 4. Get Current User Info
Write-Host "4. Testing Get Current User (GET /api/v1/auth/me)" -ForegroundColor Cyan
try {
    $response = Invoke-WebRequest -Uri "$API_URL/api/v1/auth/me" `
        -Method GET `
        -Headers @{"Authorization"="Bearer $adminToken"}
    
    Write-Host "Response: $(($response.Content | ConvertFrom-Json) | ConvertTo-Json -Depth 3)" -ForegroundColor Yellow
    Write-Host "✓ Current user info retrieved" -ForegroundColor Green
} catch {
    Write-Host "Error: $_" -ForegroundColor Red
}
Write-Host ""

# 5. Create Product with Admin Token (Should succeed)
Write-Host "5. Testing Create Product with Admin Token (Should succeed - 201)" -ForegroundColor Cyan
$productJson = @{
    nombre = "Gaming Laptop"
    descripcion = "High-end gaming laptop"
    precio = 1299.99
    stock = 5
    categoria = "Computadoras"
    sku = "LAPTOP-001"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "$API_URL/api/v1/productos" `
        -Method POST `
        -Headers @{"Content-Type"="application/json"; "Authorization"="Bearer $adminToken"} `
        -Body $productJson
    
    Write-Host "Status: $($response.StatusCode)" -ForegroundColor Yellow
    Write-Host "Response: $(($response.Content | ConvertFrom-Json) | ConvertTo-Json -Depth 3)" -ForegroundColor Yellow
    Write-Host "✓ Product created with ADMIN token" -ForegroundColor Green
} catch {
    Write-Host "Error Status: $($_.Exception.Response.StatusCode)" -ForegroundColor Red
    Write-Host "Error: $_" -ForegroundColor Red
}
Write-Host ""

# 6. Create Product with User Token (Should fail)
Write-Host "6. Testing Create Product with User Token (Should fail - 403)" -ForegroundColor Cyan
$productJson2 = @{
    nombre = "Phone"
    descripcion = "Smartphone"
    precio = 599.99
    stock = 10
    categoria = "Telefonos"
    sku = "PHONE-001"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "$API_URL/api/v1/productos" `
        -Method POST `
        -Headers @{"Content-Type"="application/json"; "Authorization"="Bearer $userToken"} `
        -Body $productJson2 -ErrorAction SilentlyContinue
    
    Write-Host "Status: $($response.StatusCode)" -ForegroundColor Yellow
} catch {
    Write-Host "Status: $($_.Exception.Response.StatusCode)" -ForegroundColor Red
    if ($_.Exception.Response.StatusCode -eq "Forbidden") {
        Write-Host "✓ Access denied as expected (USER role)" -ForegroundColor Green
    }
}
Write-Host ""

# 7. Access Public Endpoint (No token required)
Write-Host "7. Testing Public Endpoint (GET /api/v1/productos - No token)" -ForegroundColor Cyan
try {
    $response = Invoke-WebRequest -Uri "$API_URL/api/v1/productos" `
        -Method GET
    
    Write-Host "Status: $($response.StatusCode)" -ForegroundColor Yellow
    Write-Host "Response Count: $(($response.Content | ConvertFrom-Json).Content.Count) items" -ForegroundColor Yellow
    Write-Host "✓ Public endpoint accessible without token" -ForegroundColor Green
} catch {
    Write-Host "Error: $_" -ForegroundColor Red
}
Write-Host ""

# 8. Invalid Token Test
Write-Host "8. Testing Invalid Token (Should fail - 401)" -ForegroundColor Cyan
try {
    $response = Invoke-WebRequest -Uri "$API_URL/api/v1/auth/me" `
        -Method GET `
        -Headers @{"Authorization"="Bearer invalid_token_12345"} -ErrorAction SilentlyContinue
    
    Write-Host "Status: $($response.StatusCode)" -ForegroundColor Yellow
} catch {
    Write-Host "Status: $($_.Exception.Response.StatusCode)" -ForegroundColor Red
    if ($_.Exception.Response.StatusCode -eq "Unauthorized") {
        Write-Host "✓ Invalid token rejected as expected" -ForegroundColor Green
    }
}
Write-Host ""

# 9. Missing Token Test
Write-Host "9. Testing Missing Token on Protected Endpoint (Should fail - 401)" -ForegroundColor Cyan
$productJson3 = @{
    nombre = "Tablet"
    descripcion = "Tablet device"
    precio = 399.99
    stock = 3
    categoria = "Tablets"
    sku = "TABLET-001"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "$API_URL/api/v1/productos" `
        -Method POST `
        -Headers @{"Content-Type"="application/json"} `
        -Body $productJson3 -ErrorAction SilentlyContinue
    
    Write-Host "Status: $($response.StatusCode)" -ForegroundColor Yellow
} catch {
    Write-Host "Status: $($_.Exception.Response.StatusCode)" -ForegroundColor Red
    if ($_.Exception.Response.StatusCode -eq "Unauthorized") {
        Write-Host "✓ Protected endpoint requires token" -ForegroundColor Green
    }
}
Write-Host ""

# 10. Logout Test
Write-Host "10. Testing Logout" -ForegroundColor Cyan
try {
    $response = Invoke-WebRequest -Uri "$API_URL/api/v1/auth/logout" `
        -Method POST `
        -Headers @{"Authorization"="Bearer $adminToken"}
    
    Write-Host "Response: $(($response.Content | ConvertFrom-Json) | ConvertTo-Json -Depth 3)" -ForegroundColor Yellow
    Write-Host "✓ Logout successful" -ForegroundColor Green
} catch {
    Write-Host "Error: $_" -ForegroundColor Red
}
Write-Host ""

Write-Host "=== Testing Complete ===" -ForegroundColor Cyan
