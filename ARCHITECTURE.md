# Real Estate Copilot - Architecture Summary

## Overview

This is a **Spring AI-powered MCP (Model Context Protocol) microservice** for real estate ad generation. It's designed to work as a server that exposes AI tools via the MCP protocol, enabling integration with Claude and other AI assistants.

## Architecture

```
┌─────────────────────────────────────────────────────────┐
│                MCP-Compatible Clients                    │
│  (Claude Desktop, VS Code, Custom MCP Clients, etc.)    │
└────────────────────┬────────────────────────────────────┘
                     │
        ┌────────────┼────────────┐
        │            │            │
    HTTP/SSE      JSON-RPC    Custom Protocol
        │            │            │
        └────────────┼────────────┘
                     │
┌────────────────────▼────────────────────────────────────┐
│         Spring Boot MCP Server (8080)                    │
│                                                          │
│  /mcp/sse    (Event Stream)                             │
│  /mcp/http   (HTTP Transport)                           │
│  /actuator   (Health & Info)                            │
└─────────────────────────────────────────────────────────┘
                     │
        ┌────────────┼────────────┐
        │            │            │
    Tool Discovery  Tool Registry  Execution
        │            │            │
        └────────────▼────────────┘
                     │
    ┌────────────────────────────────┐
    │  DescriptionService (@Tool)    │
    │  - generatePropertyDescription │
    │    Parameters:                 │
    │    - propertyData              │
    │    - preferences               │
    │    - photoDescriptions         │
    └────────────────────────────────┘
                     │
        ┌────────────▼────────────┐
        │   OpenAI GPT-4o API     │
        │   (Text Generation)     │
        └─────────────────────────┘
```

## Key Components

### 1. Service Layer
- **DescriptionService**: Contains business logic and MCP tools
  - Uses `@Tool` annotation for automatic tool discovery
  - Single responsibility: Real estate description generation

### 2. Data Transfer Objects (DTOs)
- **PropertyData**: Comprehensive property information
- **Preferences**: User preferences for ad generation
- **DescriptionResponse**: Structured response with description, bullets, highlights, and warnings

### 3. MCP Integration
- Automatically discovers methods annotated with `@Tool`
- Exposes them via MCP protocol
- Supports SSE and HTTP transports

### 4. Configuration
- **.env**: Secure API key management
- **application.properties**: Spring Boot and MCP configuration
- **Dockerfile**: Container deployment
- **docker-compose.yml**: Local development setup

## Data Flow

```
User Request (MCP Protocol)
         │
         ▼
    MCP Server
         │
         ▼
  Tool Router
         │
         ▼
DescriptionService.generatePropertyDescription()
         │
    ┌────┴────┐
    │          │
Input Validation  Prompt Building
    │          │
    └────┬─────┘
         │
         ▼
OpenAI API Call (GPT-4o)
         │
         ▼
Response Parsing
         │
    ┌────┴────────────────┬─────────┐
    │                     │         │
Successful Parse    JSON Parsing Error  Return Error
    │                     │         │
    └─────────┬───────────┴─────────┘
              │
              ▼
      DescriptionResponse
              │
              ▼
        MCP Client
```

## Tool Input Parameters

### PropertyData
```
{
  tipo: string,                    // piso/casa/ático/estudio/duplex
  operacion: string,               // venta/alquiler
  direccion: string,               // barrio/zona/ciudad
  m2Construidos: number,           // Square meters
  m2Utiles: number,                // Usable square meters
  habitaciones: number,            // Number of rooms
  banos: number,                   // Number of bathrooms
  planta: string,                  // Floor
  ascensor: boolean,               // Elevator availability
  orientacion: string,             // North/South/East/West
  exteriorInterior: string,        // Exterior/Interior
  estado: string,                  // renovado/a reformar/obra nueva
  anoConstruccion: number,         // Construction year
  extras: string[],                // terraza, balcón, trastero, etc.
  certificadoEnergetico: string,   // Energy rating
  precio: number,                  // Price
  gastos: number,                  // Community/IBI expenses
  disponibilidad: string,          // Availability (for rental)
  fianza: number,                  // Deposit (for rental)
  duracionMinima: string,          // Minimum stay (for rental)
  mascotas: boolean,               // Pet-friendly
  zonaTransporte: string,          // Transport description
  zonaServicios: string,           // Services description
  zonaColegios: string,            // Schools description
  zonaOcio: string,                // Leisure description
  zonaSeguridad: string,           // Safety description
  vidaBarrio: string               // Neighborhood life description
}
```

### Preferences
```
{
  tono: string,                    // premium/familiar/inversor/juvenil/neutral
  longitud: string,                // corta/media/larga
  idioma: string,                  // ES/EN
  noDecir: string[]                // List of prohibited claims
}
```

### Output
```
{
  descripcion: string,             // Main advertisement text
  bullets: string[],               // 5-8 key features
  highlights: string[],            // 3-5 differentiators
  warnings: string[]               // Validation warnings/alerts
}
```

## Deployment Options

### Local Development
```bash
./gradlew bootRun
```

### Docker
```bash
docker build -t realestatecopilot .
docker run -e OPENAI_API_KEY=sk-... -p 8080:8080 realestatecopilot
```

### Docker Compose
```bash
docker-compose up -d
```

## Integration Points

### With Claude Desktop
Configure in `claude_desktop_config.json` to add the real estate tools to Claude's available functions.

### With Custom MCP Clients
Connect to SSE endpoint: `http://localhost:8080/mcp/sse`
Or HTTP endpoint: `http://localhost:8080/mcp/http`

## Security Architecture

```
┌─────────────────────────────────────────┐
│        MCP Client (Authenticated)       │
└────────────────────┬────────────────────┘
                     │
           ┌─────────▼─────────┐
           │  MCP Protocol     │
           │  (Stateless)      │
           └──────────┬────────┘
                      │
        ┌─────────────▼─────────────┐
        │   Spring Security        │
        │   - Input Validation     │
        │   - Error Handling       │
        └──────────┬────────────────┘
                   │
    ┌──────────────▼───────────────┐
    │  Secure API Key Management   │
    │  (.env / Environment Vars)   │
    └──────────────┬───────────────┘
                   │
                   ▼
             OpenAI API
```

## Tech Stack

| Layer | Technology | Version |
|-------|-----------|---------|
| Runtime | Java | 17+ |
| Framework | Spring Boot | 4.0.6 |
| AI Framework | Spring AI | 2.0.0-M5 |
| LLM Provider | OpenAI GPT-4o | Latest |
| Protocol | MCP (Model Context Protocol) | Latest |
| Serialization | Jackson | Built-in |
| Configuration | Environment Variables | .env |
| Containerization | Docker | Latest |

## Future Roadmap

- [ ] MCP Server Starter integration
- [ ] Photo analysis with vision API
- [ ] Support for additional real estate platforms
- [ ] Database persistence
- [ ] Analytics and metrics
- [ ] A/B testing framework
- [ ] SEO optimization module
- [ ] Multi-language expansion
- [ ] Rate limiting and quota management

## Status

✅ **Production Ready** - The service is fully functional as an MCP server
⏳ **Pending** - MCP Server Starter library availability in Spring AI 2.0.0+

