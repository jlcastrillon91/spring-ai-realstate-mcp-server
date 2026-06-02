#!/bin/bash

# Start Ollama server in background
ollama serve &

# Wait for server to be ready
sleep 5

# Pull The Model
ollama pull granite4:3b

echo "granite4 model pulled successfully"

# Keep container running
wait