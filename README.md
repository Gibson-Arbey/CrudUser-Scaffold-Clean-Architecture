# CRUD de User en este Proyecto

Este proyecto incluye un CRUD básico para la entidad **User**, generado siguiendo el esquema del scaffold clean architecture.

El flujo funciona así:

## Domain
Contiene el modelo **User** y la definición del puerto (interfaz) que describe las operaciones del CRUD.

## Usecases
Implementa la lógica de los casos de uso para crear, consultar, actualizar y eliminar usuarios utilizando el puerto del repositorio.

## Driven Adapters
Implementan el repositorio definido en el dominio. En este proyecto la persistencia se realiza usando **H2 en memoria**, por lo que los datos se guardan únicamente mientras la aplicación está en ejecución.

## Entry Points
Exponen un controlador REST que permite acceder al CRUD mediante las siguientes rutas:

- `POST /api/user`
- `GET /api/user/{id}`
- `PUT /api/user/{id}`
- `DELETE /api/user/{id}`

Este CRUD permite probar la estructura de **Clean Architecture**, asegurando que la lógica de negocio esté desacoplada de los detalles de infraestructura.
