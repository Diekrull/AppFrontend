# AppFrontend

Frontend Android basico conectado al backend `AppDatabase`.

## Arquitectura

El proyecto esta organizado con Clean Architecture + MVVM:

- `data/remote/api`: contrato Retrofit contra la API Ktor.
- `data/remote/dto`: modelos JSON que viajan por HTTP.
- `data/mapper`: conversion de DTOs a modelos de dominio.
- `data/repository`: implementaciones concretas de repositorios.
- `domain/model`: entidades usadas por la app.
- `domain/repository`: contratos que desacoplan dominio de Retrofit.
- `domain/usecase`: casos de uso de login, registro y programas.
- `di`: composicion manual de dependencias.
- `presentation/main/viewmodel`: `AppViewModel`, `AppUiEvent` y estado `StateFlow`.
- `presentation/main/screen`: pantallas Compose.
- `presentation/main/components`: componentes reutilizables Compose.
- `presentation/theme`: tema Compose.

## Flujo MVVM

```text
Compose Screen -> AppUiEvent -> AppViewModel -> UseCase -> Repository -> Retrofit API
              <- AppUiState StateFlow <-
```

Las vistas no llaman repositorios ni Retrofit. Solo renderizan `AppUiState` y envian eventos al `ViewModel`.

## Backend

Por defecto usa:

```properties
BACKEND_BASE_URL=http://10.0.2.2:8080/
```

Esa URL permite que el emulador Android consuma el backend local levantado en `localhost:8080`.

## Build

```powershell
.\gradlew.bat assembleDebug
```