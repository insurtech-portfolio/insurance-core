# Responsabilidades y límites de Insurance Core

**Proyecto:** Portfolio Insurtech  
**Repositorio:** `insurance-core`  
**Tipo:** Arquitectura de software  
**Versión:** 1.0  
**Estado:** Aprobado

## 1. Propósito

Insurance Core es el componente central encargado de administrar las principales entidades y operaciones del negocio asegurador.

Su responsabilidad comprende la gestión de clientes, productos, cotizaciones y pólizas.

El proyecto constituye el núcleo funcional sobre el que se relacionan los demás componentes del ecosistema Insurtech.

## 2. Responsabilidades propias

Insurance Core será responsable de los siguientes módulos:

| Módulo | Responsabilidad |
|---|---|
| Customers | Administración de clientes, personas físicas y jurídicas. |
| Products | Administración del catálogo de productos aseguradores. |
| Quotes | Gestión de cotizaciones y sus estados. |
| Policies | Emisión y administración de pólizas. |

## 3. Funcionalidades fuera de su alcance

Las siguientes capacidades corresponden a proyectos especializados:

| Capacidad | Proyecto responsable |
|---|---|
| Cálculo de tarifas, primas y reglas de elegibilidad | Insurance Pricing Engine |
| Gestión del ciclo de vida de siniestros | Insurance Claims |
| Auditoría y trazabilidad transversal | Insurance Audit |
| Integraciones con sistemas externos | Insurance Integrations |
| Indicadores, reportes y análisis de información | Insurtech Analytics |

Insurance Core podrá intercambiar información con estos componentes, pero no asumirá sus responsabilidades funcionales.

## 4. Relaciones con los demás proyectos

- **Insurance Pricing Engine:** recibe los datos necesarios para calcular tarifas y devuelve los resultados correspondientes a las cotizaciones.
- **Insurance Claims:** consulta información de pólizas y coberturas para gestionar los siniestros.
- **Insurance Audit:** recibe información de operaciones relevantes para mantener trazabilidad.
- **Insurance Integrations:** facilita la comunicación con sistemas externos cuando sea necesario.
- **Insurtech Analytics:** consume información del ecosistema para generar indicadores y reportes.

Los mecanismos concretos de comunicación se definirán cuando se diseñen las integraciones correspondientes.

## 5. Principios de separación de responsabilidades

1. Cada proyecto debe tener una responsabilidad funcional claramente delimitada.
2. Insurance Core no debe incorporar funcionalidades especializadas que pertenecen a otros proyectos.
3. La información compartida debe tener contratos e interfaces explícitos.
4. Los módulos deben evolucionar sin generar dependencias innecesarias.
5. La arquitectura inicial priorizará un monolito modular, evitando introducir microservicios prematuramente.
6. Las decisiones de integración deberán documentarse antes de implementarse.

## 6. Alcance de esta decisión

Este documento establece los límites funcionales y las responsabilidades de Insurance Core dentro del Portfolio Insurtech.

No define todavía:
- Contratos técnicos de APIs.
- Mecanismos de comunicación entre proyectos.
- Infraestructura de despliegue.
- Diseño físico de bases de datos.
- Implementación de módulos.

Estos aspectos se documentarán cuando corresponda.

## 7. Evolución

Cualquier modificación de las responsabilidades definidas deberá justificarse y documentarse como una decisión arquitectónica.

---

**Fin del documento.**