# Portfolio Insurtech

Portfolio profesional enfocado en tecnología aplicada a la industria aseguradora (Insurtech), procesos de negocio, análisis funcional, arquitectura de software y desarrollo de aplicaciones.

## Acerca del proyecto

Este portfolio reúne una colección de proyectos independientes y de alcance controlado (MVP), orientados a demostrar conocimientos prácticos del negocio asegurador y de las tecnologías utilizadas en la industria.

Los proyectos representan distintos componentes de un ecosistema tecnológico de seguros. Cada uno tendrá responsabilidades específicas, documentación propia y una evolución incremental.

## Objetivos

- Comprender los principales procesos del negocio asegurador.
- Transformar necesidades de negocio en requerimientos y especificaciones funcionales.
- Diseñar modelos de datos relacionales y APIs REST.
- Desarrollar aplicaciones backend y frontend.
- Implementar reglas de negocio, motores de tarifas e integraciones.
- Aplicar buenas prácticas de arquitectura, ingeniería de software, testing y gestión de proyectos.
- Incorporar conocimientos de infraestructura, automatización y servicios cloud.

## Proyectos

| Proyecto | Descripción | Estado |
|---|---|---|
| Insurance Core | Gestión de clientes, productos, cotizaciones y pólizas | En desarrollo |
| Insurance Pricing Engine | Motor de tarifas, cálculos y reglas de elegibilidad | Planificado |
| Insurance Claims | Gestión del ciclo de vida de siniestros | Planificado |
| Insurance Audit | Auditoría, trazabilidad y registro de operaciones | Planificado |
| Insurance Integrations | Integraciones, intercambio de información, eventos y webhooks | Planificado |
| Insurtech Analytics | Indicadores, reportes y análisis de información aseguradora | Planificado |

## Stack tecnológico oficial

El stack tecnológico se define de manera centralizada para mantener coherencia entre los proyectos.

### Backend

- Java 21 LTS.
- Spring Boot.
- Spring Web.
- Spring Data JPA y Hibernate.
- Spring Security.
- Bean Validation.
- Maven.
- OpenAPI / Swagger.

### Frontend

- TypeScript.
- React.
- Next.js.
- HTML y CSS.
- Tailwind CSS.
- Node.js y npm para las herramientas del ecosistema frontend.

### Base de datos

- PostgreSQL.
- SQL.
- Modelado conceptual, lógico y físico.
- Flyway para migraciones de base de datos.
- DBeaver Community para administración.

### Contenedores e infraestructura

- Docker.
- Docker Compose.
- Terraform (incorporación en una etapa posterior).

### Testing y calidad

- JUnit 5 y Mockito.
- Testcontainers.
- Vitest y React Testing Library.
- Playwright.
- Checkstyle o Spotless.
- GitHub Pull Requests y revisiones de código.

### Control de versiones y colaboración

- Git.
- GitHub.
- GitHub Issues.
- GitHub Projects.
- Pull Requests.
- GitHub Actions.
- Dependabot.

### Herramientas de desarrollo

- IntelliJ IDEA para backend.
- Visual Studio Code para frontend y documentación.
- Docker Desktop.
- DBeaver Community.
- Bruno para pruebas de APIs.
- Mermaid para diagramas.

## Arquitectura y principios técnicos

- Arquitectura de monolito modular como enfoque inicial para las aplicaciones que lo requieran.
- Separación de responsabilidades y módulos de negocio.
- APIs REST para comunicación entre componentes cuando corresponda.
- Diseño orientado al dominio asegurador.
- Integridad y consistencia de los datos.
- Seguridad desde el diseño.
- Testing automatizado.
- Evolución incremental de cada MVP.

No se incorporarán microservicios prematuramente. La evolución arquitectónica deberá responder a necesidades concretas y justificadas.

## Entorno de desarrollo y despliegue

El desarrollo se realizará prioritariamente en entornos locales, utilizando Docker y Docker Compose para los componentes que requieran contenedores.

Para la publicación inicial se evaluará Render, considerando sus planes, límites y costos antes de utilizarlo.

AWS se utilizará como plataforma de aprendizaje de arquitectura cloud y servicios de infraestructura. No será obligatorio desplegar los proyectos en AWS.

La incorporación de servicios cloud o herramientas pagas requerirá evaluar previamente su costo y beneficio.

## Documentación y gestión

Cada proyecto contará con documentación funcional y técnica, que podrá incluir:

- Requerimientos y reglas de negocio.
- Procesos y casos de uso.
- Historias de usuario y criterios de aceptación.
- Modelo de datos y diccionario de datos.
- Arquitectura y especificaciones de APIs.
- Decisiones arquitectónicas.
- Estrategia y resultados de pruebas.
- Documentación de implementación e infraestructura.

El repositorio central `insurtech-portfolio` contendrá la documentación general del ecosistema y las decisiones arquitectónicas transversales.

Los repositorios individuales contendrán el código y la documentación específica de cada proyecto.

## Alcance y finalidad

Este portfolio tiene fines educativos y profesionales. Su objetivo es demostrar conocimientos del dominio asegurador, análisis funcional, diseño de soluciones, arquitectura de software y desarrollo de aplicaciones.

No representa el sistema productivo de una compañía de seguros real.

---

**Stack tecnológico de referencia:** [Stack tecnológico oficial](docs/arquitectura/stack-tecnologico.md)

