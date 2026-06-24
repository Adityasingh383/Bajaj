#!/bin/bash

# BFHL API Test Script
# This script tests the BFHL API with all three examples

# Color codes
GREEN='\033[0;32m'
BLUE='\033[0;34m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Base URL
BASE_URL="${1:-http://localhost:8080}"
ENDPOINT="/bfhl"
FULL_URL="${BASE_URL}${ENDPOINT}"

echo -e "${BLUE}=== BFHL API Test Suite ===${NC}"
echo "Testing API at: $FULL_URL"
echo ""

# Test Health Endpoint
echo -e "${BLUE}Testing Health Endpoint...${NC}"
HEALTH_URL="${BASE_URL}/bfhl/health"
HEALTH_RESPONSE=$(curl -s -w "\n%{http_code}" "$HEALTH_URL")
HEALTH_CODE=$(echo "$HEALTH_RESPONSE" | tail -n1)
HEALTH_BODY=$(echo "$HEALTH_RESPONSE" | head -n-1)

if [ "$HEALTH_CODE" -eq 200 ]; then
    echo -e "${GREEN}✓ Health Check Passed${NC}"
    echo "  Response: $HEALTH_BODY"
else
    echo -e "${RED}✗ Health Check Failed${NC}"
    echo "  Status Code: $HEALTH_CODE"
fi
echo ""

# Example A Test
echo -e "${BLUE}Example A: Mixed Data${NC}"
EXAMPLE_A='{"data": ["a", "1", "334", "4", "R", "$"]}'
echo "Request: $EXAMPLE_A"

RESPONSE_A=$(curl -s -w "\n%{http_code}" \
    -X POST "$FULL_URL" \
    -H "Content-Type: application/json" \
    -d "$EXAMPLE_A")

STATUS_A=$(echo "$RESPONSE_A" | tail -n1)
BODY_A=$(echo "$RESPONSE_A" | head -n-1)

if [ "$STATUS_A" -eq 200 ]; then
    echo -e "${GREEN}✓ Request Successful (Status: $STATUS_A)${NC}"
    echo "Response:"
    echo "$BODY_A" | jq '.' 2>/dev/null || echo "$BODY_A"
else
    echo -e "${RED}✗ Request Failed (Status: $STATUS_A)${NC}"
    echo "$BODY_A"
fi
echo ""

# Example B Test
echo -e "${BLUE}Example B: Multiple Special Characters${NC}"
EXAMPLE_B='{"data": ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]}'
echo "Request: $EXAMPLE_B"

RESPONSE_B=$(curl -s -w "\n%{http_code}" \
    -X POST "$FULL_URL" \
    -H "Content-Type: application/json" \
    -d "$EXAMPLE_B")

STATUS_B=$(echo "$RESPONSE_B" | tail -n1)
BODY_B=$(echo "$RESPONSE_B" | head -n-1)

if [ "$STATUS_B" -eq 200 ]; then
    echo -e "${GREEN}✓ Request Successful (Status: $STATUS_B)${NC}"
    echo "Response:"
    echo "$BODY_B" | jq '.' 2>/dev/null || echo "$BODY_B"
else
    echo -e "${RED}✗ Request Failed (Status: $STATUS_B)${NC}"
    echo "$BODY_B"
fi
echo ""

# Example C Test
echo -e "${BLUE}Example C: Only Strings${NC}"
EXAMPLE_C='{"data": ["A", "ABCD", "DOE"]}'
echo "Request: $EXAMPLE_C"

RESPONSE_C=$(curl -s -w "\n%{http_code}" \
    -X POST "$FULL_URL" \
    -H "Content-Type: application/json" \
    -d "$EXAMPLE_C")

STATUS_C=$(echo "$RESPONSE_C" | tail -n1)
BODY_C=$(echo "$RESPONSE_C" | head -n-1)

if [ "$STATUS_C" -eq 200 ]; then
    echo -e "${GREEN}✓ Request Successful (Status: $STATUS_C)${NC}"
    echo "Response:"
    echo "$BODY_C" | jq '.' 2>/dev/null || echo "$BODY_C"
else
    echo -e "${RED}✗ Request Failed (Status: $STATUS_C)${NC}"
    echo "$BODY_C"
fi
echo ""

# Summary
echo -e "${BLUE}=== Test Summary ===${NC}"
TOTAL_TESTS=4
PASSED_TESTS=0

[ "$HEALTH_CODE" -eq 200 ] && ((PASSED_TESTS++))
[ "$STATUS_A" -eq 200 ] && ((PASSED_TESTS++))
[ "$STATUS_B" -eq 200 ] && ((PASSED_TESTS++))
[ "$STATUS_C" -eq 200 ] && ((PASSED_TESTS++))

if [ "$PASSED_TESTS" -eq "$TOTAL_TESTS" ]; then
    echo -e "${GREEN}All tests passed! ($PASSED_TESTS/$TOTAL_TESTS)${NC}"
else
    echo -e "${RED}Some tests failed. Passed: $PASSED_TESTS/$TOTAL_TESTS${NC}"
fi
