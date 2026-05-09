#!/bin/bash

# Real Estate Copilot MCP Server - Quick Start Guide

echo "❯ Real Estate Copilot MCP Server Setup"
echo ""
echo "Step 1: Create .env file with your OpenAI API key"
echo "---"

if [ ! -f .env ]; then
    echo "Creating .env file..."
    cat > .env << EOF
OPENAI_API_KEY=sk-proj-your-api-key-here
EOF
    echo "✓ .env file created. Please update it with your actual OpenAI API key."
else
    echo "✓ .env file already exists"
fi

echo ""
echo "Step 2: Build the project"
echo "---"
echo "Run: ./gradlew build"
echo ""

echo "Step 3: Start the MCP Server"
echo "---"
echo "Option A - Run locally:"
echo "  ./gradlew bootRun"
echo ""
echo "Option B - Run with Docker:"
echo "  docker-compose up -d"
echo ""

echo "Step 4: Verify the server is running"
echo "---"
echo "Check health: curl http://localhost:8080/actuator/health"
echo ""

echo "Step 5: Connect your MCP client"
echo "---"
echo "The server exposes tools via MCP protocol."
echo "Available tool: generatePropertyDescription"
echo ""
echo "For Claude Desktop integration, see README_MCP_SERVER.md"
echo ""

echo "Step 6: Call the tool"
echo "---"
echo "Example request:"
echo '{
  "propertyData": {
    "tipo": "piso",
    "operacion": "venta",
    "m2Construidos": 120,
    "habitaciones": 3,
    "banos": 2,
    "precio": 450000,
    "direccion": "Barcelona"
  },
  "preferences": {
    "tono": "premium",
    "longitud": "media",
    "idioma": "ES"
  },
  "photoDescriptions": [
    "Spacious living room",
    "Modern kitchen"
  ]
}'
echo ""

echo "📚 For more information, see README_MCP_SERVER.md"
echo ""

