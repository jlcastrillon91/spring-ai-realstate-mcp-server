# Real Estate Copilot - MCP Server

This is a Spring AI-powered MCP (Model Context Protocol) server for real estate ad generation. It provides tools for generating professional property descriptions for Idealista and other real estate platforms.

## Features

- **Property Description Generation**: Creates customized real estate ad descriptions based on property data, preferences, and photo descriptions
- **MCP Protocol Support**: Exposes tools via the Model Context Protocol for integration with Claude, VS Code extensions, and other MCP-compatible clients
- **OpenAI Integration**: Uses GPT-4o for intelligent copywriting
- **Compliance Checking**: Validates descriptions for accuracy and compliance with real estate best practices
- **Multi-language Support**: Can generate descriptions in Spanish (ES) and English (EN)

## Project Structure

```
src/main/java/com/realestate/realestatecopilot/
├── RealestatecopilotApplication.java     # Main Spring Boot application
├── dto/
│   ├── PropertyData.java                 # Property information model
│   ├── Preferences.java                  # Copy preferences model
│   └── DescriptionResponse.java          # Response model
└── service/
    └── DescriptionService.java           # MCP tools (tools are discovered here)
```

## Available MCP Tools

### `generatePropertyDescription`

Generates a professional real estate ad description for Idealista.

**Parameters:**
- `propertyData` (PropertyData): Complete property information
  - `tipo`: Type (piso/casa/ático/estudio/duplex)
  - `operacion`: Operation (venta/alquiler)
  - `m2Construidos`: Built square meters
  - `m2Utiles`: Usable square meters
  - `habitaciones`: Number of rooms
  - `banos`: Number of bathrooms
  - `precio`: Price
  - And many more property details...

- `preferences` (Preferences): Copy preferences
  - `tono`: Tone (premium/familiar/inversor/juvenil/neutral)
  - `longitud`: Length (corta/media/larga)
  - `idioma`: Language (ES/EN)
  - `noDecir`: List of prohibited claims

- `photoDescriptions` (List<String>): Descriptions of property photos
  - e.g., ["Bright living room", "Modern kitchen", "Master bedroom with view"]

**Response:**
```json
{
  "descripcion": "Main ad text...",
  "bullets": ["Feature 1", "Feature 2", ...],
  "highlights": ["Highlight 1", "Highlight 2", ...],
  "warnings": ["Optional warning if needed"]
}
```

## Using the MCP Server

### 1. Start the Server

```bash
# Load environment variables
export $(cat .env | xargs)

# Run the application
./gradlew bootRun
```

The server will start on `http://localhost:8080`

### 2. Connect via MCP Client

#### Option A: Claude Desktop Configuration

Add to your `claude_desktop_config.json`:

```json
{
  "mcpServers": {
    "realestatecopilot": {
      "command": "java",
      "args": [
        "-jar",
        "/path/to/realestatecopilot-0.0.1-SNAPSHOT.jar"
      ],
      "env": {
        "OPENAI_API_KEY": "your-api-key"
      }
    }
  }
}
```

#### Option B: HTTP/SSE Transport (When MCP Starter is Available)

The server will expose MCP endpoints:
- **SSE Transport**: `http://localhost:8080/mcp/sse`
- **HTTP Transport**: `http://localhost:8080/mcp/http`

### 3. Call Tools

Once connected, you can call the `generatePropertyDescription` tool:

```python
# Example using MCP client
response = client.call_tool(
    tool_name="generatePropertyDescription",
    arguments={
        "propertyData": {
            "tipo": "piso",
            "operacion": "venta",
            "m2Construidos": 120,
            "m2Utiles": 105,
            "habitaciones": 3,
            "banos": 2,
            "precio": 450000,
            "direccion": "Eixample, Barcelona",
            ...
        },
        "preferences": {
            "tono": "premium",
            "longitud": "media",
            "idioma": "ES",
            "noDecir": ["vistas al mar"]
        },
        "photoDescriptions": [
            "Spacious living room with natural light",
            "Modern equipped kitchen",
            "Master bedroom with built-in wardrobes",
            ...
        ]
    }
)
```

## Configuration

### Environment Variables

Create a `.env` file in the project root:

```env
OPENAI_API_KEY=sk-proj-your-api-key-here
```

### Application Properties

Edit `src/main/resources/application.properties`:

```properties
spring.ai.openai.api-key=${OPENAI_API_KEY}
spring.ai.openai.chat.options.model=gpt-4o
```

## Building the Project

```bash
# Build
./gradlew build

# Run tests
./gradlew test

# Run the application
./gradlew bootRun
```

## Dependencies

- Spring Boot 4.0.6
- Spring AI 2.0.0-M5
- OpenAI API (via Spring AI)
- Jackson for JSON processing
- Java 17+

## Future Enhancements

- [ ] MCP Server Starter integration (when available in Spring AI 2.0.0)
- [ ] Photo analysis using OpenAI Vision API
- [ ] Multi-language support enhancement
- [ ] Database persistence for generated descriptions
- [ ] Real estate market analysis integration
- [ ] SEO optimization suggestions
- [ ] A/B testing descriptions

## Security Notes

- ⚠️ Never commit your OpenAI API key to version control
- Use `.env` file for local development (included in `.gitignore`)
- Deploy with secure environment variable injection
- Validate all user inputs before processing

## License

Proprietary - Real Estate Copilot

## Support

For issues or questions about this MCP server, please refer to the Spring AI documentation:
- [Spring AI Documentation](https://docs.spring.io/spring-ai/reference/)
- [MCP Protocol](https://modelcontextprotocol.io/)

