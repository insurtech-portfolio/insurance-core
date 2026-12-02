# Pruebas de integridad del módulo de clientes

## 1. Objetivo

Documentar las pruebas realizadas sobre el esquema de base de datos del módulo de clientes de Insurance Core, con el objetivo de verificar las restricciones de integridad, las relaciones entre tablas y el comportamiento de las transacciones en PostgreSQL.

## 2. Entorno de pruebas

- Motor de base de datos: PostgreSQL 17.
- Entorno de ejecución: Docker Compose.
- Base de datos: `insurance_core`.
- Esquema: `public`.
- Módulo: Customers.
- Script de creación: `infrastructure/database/sql/001_create_customer_schema.sql`.

## 3. Tablas involucradas

| Tabla | Responsabilidad |
|---|---|
| `party` | Representación de personas físicas y jurídicas. |
| `natural_person` | Información específica de personas físicas. |
| `legal_entity` | Información específica de personas jurídicas. |
| `customer` | Registro de entidades como clientes. |
| `party_identification` | Documentos de identificación asociados a una entidad. |

## 4. Pruebas de integridad estructural

| ID | Restricción | Caso probado | Resultado |
|---|---|---|---|
| INT-001 | CHECK | Rechazo de un tipo de entidad inválido. | Superada |
| INT-002 | NOT NULL | Rechazo de un valor nulo en `party_type`. | Superada |
| INT-003 | FOREIGN KEY | Rechazo de un cliente asociado a un `party` inexistente. | Superada |
| INT-004 | UNIQUE | Rechazo de una segunda asociación del mismo `party_id` en `customer`. | Superada |
| INT-005 | ON DELETE RESTRICT | Rechazo de la eliminación de un `party` referenciado por `customer`. | Superada |
| INT-006 | UNIQUE compuesta | Rechazo de una identificación duplicada para la combinación tipo, número y país emisor. | Superada |

## 5. Pruebas de inserción y consulta

### INT-007. Registro de persona física

Se creó una entidad de tipo `NATURAL_PERSON` y se registraron sus datos específicos en `natural_person`.

Posteriormente se asoció la entidad a `customer`.

Se verificó la información mediante una consulta con `INNER JOIN` entre:

- `party`
- `natural_person`
- `customer`

Resultado: inserción y consulta exitosas.

### INT-008. Registro de persona jurídica

Se creó una entidad de tipo `LEGAL_ENTITY` y se registró su razón social en `legal_entity`.

Posteriormente se asoció la entidad a `customer`.

Se verificó la información mediante una consulta con `INNER JOIN` entre:

- `party`
- `legal_entity`
- `customer`

Resultado: inserción y consulta exitosas.

## 6. Pruebas de transacciones

Las pruebas utilizaron transacciones explícitas mediante `BEGIN` y `ROLLBACK`.

Se verificó que:

- Las operaciones válidas pueden ejecutarse dentro de una transacción.
- Las restricciones impiden operaciones incompatibles con el modelo.
- Una transacción que presenta un error queda en estado abortado hasta ejecutar `ROLLBACK`.
- El cierre de una conexión sin confirmar una transacción revierte los cambios pendientes.
- Los registros ficticios pueden descartarse sin modificar el esquema.

Resultado: comportamiento transaccional comprobado.

## 7. Limpieza posterior a las pruebas

Al finalizar las pruebas se verificó que las cinco tablas no conservaran registros de prueba.

| Tabla | Registros |
|---|---:|
| `party` | 0 |
| `natural_person` | 0 |
| `legal_entity` | 0 |
| `customer` | 0 |
| `party_identification` | 0 |

Resultado: base de datos sin datos residuales de las pruebas.

## 8. Reglas de integridad de negocio

La base de datos garantiza las restricciones estructurales mediante claves primarias, claves foráneas, restricciones `CHECK`, restricciones `UNIQUE` y reglas de nulabilidad.

Sin embargo, existe una regla de negocio que involucra varias tablas:

- Una entidad `party` de tipo `NATURAL_PERSON` debe tener exactamente una especialización en `natural_person`.
- Una entidad `party` de tipo `LEGAL_ENTITY` debe tener exactamente una especialización en `legal_entity`.
- Una entidad `party` no puede tener ambas especializaciones simultáneamente.

Esta regla será implementada inicialmente en la capa de servicios de dominio de Spring Boot, mediante operaciones transaccionales (`@Transactional`).

La creación y modificación de entidades `party` deberá realizarse mediante servicios de dominio transaccionales de Spring Boot, evitando escrituras directas que puedan dejar inconsistencias entre la entidad principal y sus especializaciones.

De esta manera, PostgreSQL protege la integridad estructural y Spring Boot coordina las reglas de negocio que involucran varias entidades.

**Estado:** pendiente de implementación y pruebas automatizadas en la capa de servicios Java.

## 9. Conclusión

Las pruebas realizadas permiten verificar el funcionamiento de las principales restricciones de integridad del esquema de clientes, las relaciones entre las tablas y las operaciones transaccionales.

El esquema acepta los registros válidos y rechaza las operaciones que incumplen las restricciones definidas.

La validación de las reglas de especialización queda pendiente de implementación en la lógica de negocio de Insurance Core.

**Estado de las pruebas SQL: satisfactorio.**