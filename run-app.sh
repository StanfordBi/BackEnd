#!/bin/bash

# Script to run the Spring Boot application with environment variables
# Usage: ./run-app.sh

echo "🚀 Starting University Registration System..."

# Check if .env file exists
if [ -f ".env" ]; then
    echo "📁 Loading environment variables from .env file..."
    export $(cat .env | xargs)
else
    echo "⚠️  .env file not found. Using default values or system environment variables."
    echo "💡 Tip: Copy .env.template to .env and update with your values"
fi

echo "🔧 Current configuration:"
echo "  - Database URL: ${DB_URL:-Using default from application.properties}"
echo "  - Database User: ${DB_USERNAME:-Using default from application.properties}"
echo "  - JWT Secret: ${JWT_SECRET:-(Using default development key)}"

echo ""
echo "🏃 Starting application..."
mvn spring-boot:run
