A URL Shortener built using Spring Boot, designed with collision-free ID generation, domain-based analytics, caching, and containerized deployment using Docker & GitHub Actions.

Key Features:
✅ Deterministic, collision-free short URL generation
✅ Short URLs in the format: iab.ly/<code>
✅ Token-range–based ID generator (no random collisions)
✅ Base62 encoding (a–z A–Z 0–9)
✅ Idempotent API (same long URL → same short URL)
✅ In-memory cache for fast lookups
✅ Redirect API (GET /{code})
✅ Domain-based usage metrics (Top 3 domains)
✅ H2 in-memory database
✅ Fully containerized using Docker

Endpoints:
1. Shorten URL- POST /api/shorten?url=<longUrl>
2. Redirect to Original URL - GET /{code}
3. Metrics – Top 3 Domains - GET /api/metrics/top-domains
