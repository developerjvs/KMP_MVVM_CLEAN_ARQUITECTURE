# data/remote

Todo lo que habla con la **API REST** de [Rick and Morty](https://rickandmortyapi.com/) usando Ktor.

| Elemento | Qué es |
|---|---|
| `HttpClientFactory.kt` | Crea el `HttpClient` de Ktor: URL base, JSON, timeout, logs. El engine (OkHttp / Darwin) llega de cada plataforma |
| `api/` | Endpoints: una interfaz y su implementación con Ktor |
| `dto/` | Clases que copian la forma del JSON (`@Serializable`) |

Flujo de una petición:

```
CharacterApiImpl ──GET /character──▶ API
        │ JSON → CharacterDto (kotlinx.serialization)
        ▼
CharacterRemoteDataSourceImpl → CharacterRepositoryImpl → toDomain() → Character
```
