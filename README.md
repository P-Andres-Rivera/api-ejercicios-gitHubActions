# 🧪 API Ejercicios – Team G2 2026 | Karate Framework

Proyecto de automatización de pruebas de API REST usando **Karate Framework** con **JUnit 5** y **Maven**, orientado al equipo QA G2 2026.

---

## 🛠️ Tecnologías

| Herramienta     | Versión  |
|-----------------|----------|
| Java            | 1.8+     |
| Maven           | 3.x      |
| Karate          | 1.3.1    |
| JUnit           | 5        |

---

## 📁 Estructura del Proyecto

```
api-ejercicios-team-g2-2026-gha/
├── pom.xml                              # Configuración Maven y dependencias
└── src/
    └── test/
        └── java/
            ├── karate-config.js         # Configuración global (URL base, entornos)
            ├── logback-test.xml         # Configuración de logs
            ├── bdd/
            │   ├── ConfigTest.java      # Runner paralelo principal (JUnit 5)
            │   ├── TestRunner.java      # Runner individual (por anotación @Karate.Test)
            │   └── auth/
            │       ├── login.feature    # Escenarios de autenticación / generación de token
            │       ├── accounts.feature # Escenarios de cuentas bancarias
            │       ├── card.feature     # Escenarios de tarjetas
            │       └── payment.feature  # Escenarios de pagos de servicios
            └── resources/
                ├── json/
                │   ├── requests.json    # Cuerpos de petición reutilizables
                │   └── schemas.json     # Esquemas de validación de respuestas
                └── csv/
                    └── auth/
                        ├── dataLogin.csv   # Datos para login
                        ├── cuentas.csv     # Datos para creación de cuentas
                        ├── tarjeta.csv     # Datos para creación de tarjetas
                        └── payment.csv     # Datos para pagos
```

---

## ⚙️ Configuración Base

La URL base de la API se configura en `karate-config.js`:

```javascript
urlBase: 'https://bankapi-n1t8.onrender.com'
```

---

## 🏷️ Tags disponibles

Los tags permiten ejecutar escenarios específicos de forma independiente.

### `login.feature`
| Tag      | Escenario                        |
|----------|----------------------------------|
| `@token` | CP01 - Crear token de usuario    |

### `payment.feature`
| Tag                    | Escenario                                    |
|------------------------|----------------------------------------------|
| `@listarServicios`     | Listar servicios de pago                     |
| `@pagarServicio`       | Pagar un servicio                            |
| `@listarServiciosPagados` | Listar servicios pagados                  |
| `@success`             | Escenarios con respuesta exitosa (200/201)   |
| `@unauthorized`        | Escenarios sin autorización (401)            |

### `card.feature`
| Tag               | Escenario                           |
|-------------------|-------------------------------------|
| `@tarjeta`        | Suite completa de tarjetas (feature) |
| `@crearCuenta`    | CP01 - Crear cuenta                 |
| `@crearTarjeta`   | CP02 - Crear tarjeta                |
| `@obtenerTarjeta` | CP03 - Obtener tarjeta por ID       |
| `@consultarTarjeta` | CP04 - Consultar todas las tarjetas |

---

## ▶️ Ejecución de Pruebas

### ✅ Ejecutar todas las pruebas (en paralelo)

```bash
mvn test -Dtest=ConfigTest
```

### ✅ Ejecutar todas las pruebas (runner individual)

```bash
mvn test -Dtest=TestRunner
```

---

## 🏷️ Ejecución por Tags

El runner está configurado para leer el tag directamente con `-Dtags`, sin necesidad de escribir el classpath ni usar `karate.options`:

```bash
mvn test -Dtest=ConfigTest -Dtags=@<nombreTag>
```

### Ejemplos

#### Ejecutar solo escenarios de pagar servicio
```bash
mvn test -Dtest=ConfigTest -Dtags=@pagarServicio
```

#### Ejecutar solo escenarios no autorizados (401)
```bash
mvn test -Dtest=ConfigTest -Dtags=@unauthorized
```

#### Ejecutar solo escenarios de listar servicios de pago
```bash
mvn test -Dtest=ConfigTest -Dtags=@listarServicios
```

#### Ejecutar solo escenarios de tarjetas
```bash
mvn test -Dtest=ConfigTest -Dtags=@tarjeta
```

#### Ejecutar solo creación de tarjeta
```bash
mvn test -Dtest=ConfigTest -Dtags=@crearTarjeta
```

#### Combinar múltiples tags (AND)
```bash
mvn test -Dtest=ConfigTest "-Dtags=@pagarServicio and @success"
```

#### Excluir un tag
```bash
mvn test -Dtest=ConfigTest -Dtags=~@unauthorized
```

#### Ejecutar todo sin filtro de tags
```bash
mvn test -Dtest=ConfigTest
```

---

## 📊 Reportes

Después de cada ejecución, los reportes se generan automáticamente en:

```
target/karate-reports/
├── karate-summary.html     # Resumen general
├── karate-timeline.html    # Línea de tiempo de ejecución
└── karate-tags.html        # Resumen por tags
```

Abre `karate-summary.html` en tu navegador para visualizar los resultados.

---

## 📌 Notas

- El token de autenticación se genera automáticamente en el `Background` de cada feature mediante `login.feature@token`.
- Los datos de prueba se parametrizan usando archivos **CSV** ubicados en `resources/csv/auth/`.
- Los esquemas de validación y cuerpos de petición están centralizados en `resources/json/`.

