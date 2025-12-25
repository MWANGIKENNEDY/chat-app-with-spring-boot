#!/bin/bash

# Chat Application API Test Script
# This script tests all the main API endpoints

echo "🚀 Testing Chat Application API"
echo "================================"

BASE_URL="http://localhost:8080"

echo ""
echo "1. Testing Application Health..."
response=$(curl -s -o /dev/null -w "%{http_code}" $BASE_URL/)
if [ $response -eq 200 ]; then
    echo "✅ Application is running (HTTP $response)"
else
    echo "❌ Application not accessible (HTTP $response)"
    exit 1
fi

echo ""
echo "2. Testing Swagger UI..."
response=$(curl -s -o /dev/null -w "%{http_code}" $BASE_URL/swagger-ui/index.html)
if [ $response -eq 200 ]; then
    echo "✅ Swagger UI accessible (HTTP $response)"
else
    echo "❌ Swagger UI not accessible (HTTP $response)"
fi

echo ""
echo "3. Testing API Documentation..."
response=$(curl -s -o /dev/null -w "%{http_code}" $BASE_URL/api-docs)
if [ $response -eq 200 ]; then
    echo "✅ API docs accessible (HTTP $response)"
else
    echo "❌ API docs not accessible (HTTP $response)"
fi

echo ""
echo "4. Testing User Registration..."
register_response=$(curl -s -X POST $BASE_URL/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"testpass123"}')

if echo "$register_response" | grep -q "token"; then
    echo "✅ User registration successful"
    token=$(echo "$register_response" | grep -o '"token":"[^"]*"' | cut -d'"' -f4)
    echo "   JWT Token received: ${token:0:20}..."
else
    echo "⚠️  User registration response: $register_response"
fi

echo ""
echo "5. Testing User Login..."
login_response=$(curl -s -X POST $BASE_URL/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"testpass123"}')

if echo "$login_response" | grep -q "token"; then
    echo "✅ User login successful"
    token=$(echo "$login_response" | grep -o '"token":"[^"]*"' | cut -d'"' -f4)
    echo "   JWT Token: ${token:0:20}..."
else
    echo "⚠️  User login response: $login_response"
fi

if [ -n "$token" ]; then
    echo ""
    echo "6. Testing Chat Room Creation..."
    room_response=$(curl -s -X POST $BASE_URL/api/rooms \
      -H "Content-Type: application/json" \
      -H "Authorization: Bearer $token" \
      -d '{"name":"Test Room"}')
    
    if echo "$room_response" | grep -q "id"; then
        echo "✅ Chat room creation successful"
        room_id=$(echo "$room_response" | grep -o '"id":[0-9]*' | cut -d':' -f2)
        echo "   Room ID: $room_id"
    else
        echo "⚠️  Chat room creation response: $room_response"
    fi

    echo ""
    echo "7. Testing Get All Rooms..."
    rooms_response=$(curl -s -X GET $BASE_URL/api/rooms \
      -H "Authorization: Bearer $token")
    
    if echo "$rooms_response" | grep -q "\["; then
        echo "✅ Get all rooms successful"
        echo "   Response: ${rooms_response:0:100}..."
    else
        echo "⚠️  Get rooms response: $rooms_response"
    fi

    if [ -n "$room_id" ]; then
        echo ""
        echo "8. Testing Join Room..."
        join_response=$(curl -s -X POST $BASE_URL/api/rooms/$room_id/join \
          -H "Authorization: Bearer $token")
        
        if echo "$join_response" | grep -q "Successfully joined"; then
            echo "✅ Join room successful"
        else
            echo "⚠️  Join room response: $join_response"
        fi

        echo ""
        echo "9. Testing Get Room Messages..."
        messages_response=$(curl -s -X GET $BASE_URL/api/rooms/$room_id/messages \
          -H "Authorization: Bearer $token")
        
        if echo "$messages_response" | grep -q "\["; then
            echo "✅ Get room messages successful"
            echo "   Messages: ${messages_response:0:50}..."
        else
            echo "⚠️  Get messages response: $messages_response"
        fi
    fi
fi

echo ""
echo "10. Testing H2 Console..."
response=$(curl -s -o /dev/null -w "%{http_code}" $BASE_URL/h2-console)
if [ $response -eq 200 ]; then
    echo "✅ H2 Console accessible (HTTP $response)"
else
    echo "❌ H2 Console not accessible (HTTP $response)"
fi

echo ""
echo "================================"
echo "🎉 API Testing Complete!"
echo ""
echo "📚 Access Points:"
echo "   • Main App: $BASE_URL/"
echo "   • Swagger UI: $BASE_URL/swagger-ui/index.html"
echo "   • API Docs: $BASE_URL/api-docs"
echo "   • H2 Console: $BASE_URL/h2-console"
echo ""
echo "🔧 Next Steps:"
echo "   1. Take Swagger UI screenshots using SWAGGER_SCREENSHOTS_GUIDE.md"
echo "   2. Place screenshots in the screenshots/ directory"
echo "   3. Verify README.md displays correctly with images"
echo "   4. Push to GitHub repository"