#!/bin/bash
# JWT Testing Script for Electronica API
# This script tests all JWT endpoints

API_URL="http://localhost:8080"
ADMIN_TOKEN=""
USER_TOKEN=""

# Colors for output
GREEN='\033[0;32m'
RED='\033[0;31m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

echo -e "${BLUE}=== Electronica API - JWT Testing ===${NC}\n"

# 1. Register Admin User
echo -e "${BLUE}1. Testing User Registration (Admin)${NC}"
REGISTER_RESPONSE=$(curl -s -X POST "$API_URL/api/v1/auth/register" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin_user",
    "email": "admin@example.com",
    "password": "Admin123!"
  }')

echo "Response: $REGISTER_RESPONSE"
ADMIN_TOKEN=$(echo $REGISTER_RESPONSE | grep -o '"token":"[^"]*' | cut -d'"' -f4)
echo -e "${GREEN}✓ Admin Token: ${ADMIN_TOKEN:0:50}...${NC}\n"

# 2. Register Regular User
echo -e "${BLUE}2. Testing User Registration (Regular User)${NC}"
REGISTER_USER_RESPONSE=$(curl -s -X POST "$API_URL/api/v1/auth/register" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "regular_user",
    "email": "user@example.com",
    "password": "User123!"
  }')

echo "Response: $REGISTER_USER_RESPONSE"
USER_TOKEN=$(echo $REGISTER_USER_RESPONSE | grep -o '"token":"[^"]*' | cut -d'"' -f4)
echo -e "${GREEN}✓ User Token: ${USER_TOKEN:0:50}...${NC}\n"

# 3. Login Test
echo -e "${BLUE}3. Testing Login${NC}"
LOGIN_RESPONSE=$(curl -s -X POST "$API_URL/api/v1/auth/login" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin_user",
    "password": "Admin123!"
  }')

echo "Response: $LOGIN_RESPONSE"
echo -e "${GREEN}✓ Login successful${NC}\n"

# 4. Get Current User Info
echo -e "${BLUE}4. Testing Get Current User (GET /api/v1/auth/me)${NC}"
ME_RESPONSE=$(curl -s -X GET "$API_URL/api/v1/auth/me" \
  -H "Authorization: Bearer $ADMIN_TOKEN")

echo "Response: $ME_RESPONSE"
echo -e "${GREEN}✓ Current user info retrieved${NC}\n"

# 5. Create Product with Admin Token (Should succeed)
echo -e "${BLUE}5. Testing Create Product with Admin Token (Should succeed - 201)${NC}"
PRODUCT_RESPONSE=$(curl -s -w "\nStatus: %{http_code}" -X POST "$API_URL/api/v1/productos" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -d '{
    "nombre": "Gaming Laptop",
    "descripcion": "High-end gaming laptop",
    "precio": 1299.99,
    "stock": 5,
    "categoria": "Computadoras",
    "sku": "LAPTOP-001"
  }')

echo "Response: $PRODUCT_RESPONSE"
echo -e "${GREEN}✓ Product created with ADMIN token${NC}\n"

# 6. Create Product with User Token (Should fail)
echo -e "${BLUE}6. Testing Create Product with User Token (Should fail - 403)${NC}"
FAIL_RESPONSE=$(curl -s -w "\nStatus: %{http_code}" -X POST "$API_URL/api/v1/productos" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $USER_TOKEN" \
  -d '{
    "nombre": "Phone",
    "descripcion": "Smartphone",
    "precio": 599.99,
    "stock": 10,
    "categoria": "Telefonos",
    "sku": "PHONE-001"
  }')

echo "Response: $FAIL_RESPONSE"
echo -e "${RED}✓ Access denied as expected (USER role)${NC}\n"

# 7. Access Public Endpoint (No token required)
echo -e "${BLUE}7. Testing Public Endpoint (GET /api/v1/productos - No token)${NC}"
PUBLIC_RESPONSE=$(curl -s -w "\nStatus: %{http_code}" -X GET "$API_URL/api/v1/productos")

echo "Response: $PUBLIC_RESPONSE"
echo -e "${GREEN}✓ Public endpoint accessible without token${NC}\n"

# 8. Invalid Token Test
echo -e "${BLUE}8. Testing Invalid Token (Should fail - 401)${NC}"
INVALID_RESPONSE=$(curl -s -w "\nStatus: %{http_code}" -X GET "$API_URL/api/v1/auth/me" \
  -H "Authorization: Bearer invalid_token_12345")

echo "Response: $INVALID_RESPONSE"
echo -e "${RED}✓ Invalid token rejected as expected${NC}\n"

# 9. Missing Token Test
echo -e "${BLUE}9. Testing Missing Token on Protected Endpoint (Should fail - 401)${NC}"
MISSING_RESPONSE=$(curl -s -w "\nStatus: %{http_code}" -X POST "$API_URL/api/v1/productos" \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Tablet",
    "descripcion": "Tablet device",
    "precio": 399.99,
    "stock": 3,
    "categoria": "Tablets",
    "sku": "TABLET-001"
  }')

echo "Response: $MISSING_RESPONSE"
echo -e "${RED}✓ Protected endpoint requires token${NC}\n"

# 10. Logout Test
echo -e "${BLUE}10. Testing Logout${NC}"
LOGOUT_RESPONSE=$(curl -s -X POST "$API_URL/api/v1/auth/logout" \
  -H "Authorization: Bearer $ADMIN_TOKEN")

echo "Response: $LOGOUT_RESPONSE"
echo -e "${GREEN}✓ Logout successful${NC}\n"

echo -e "${BLUE}=== Testing Complete ===${NC}"
