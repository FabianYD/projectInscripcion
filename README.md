# projectInscripcion

Proyecto Java EE (EAR + EJB + Web) para gestión de inscripciones.

## Estructura

- `inscripcion/`  Proyecto EAR.
- `inscripcionEJB/`  Proyecto EJB (JPA + lógica de negocio).
- `inscripcionWeb/`  Proyecto Web (JSF/PrimeFaces).

## Requisitos

- Eclipse IDE for Enterprise Java and Web Developers (Eclipse EE).
- Servidor compatible Java EE/Jakarta EE (ej. WildFly).
- Base de datos y **DataSource JTA** configurado en el servidor.

Este proyecto usa el `persistence-unit` **`inscripcionDS`** con el datasource JNDI:

- `java:/inscripcionDS`

(ver `inscripcionEJB/ejbModule/META-INF/persistence.xml`).

## Clonar desde GitHub

1. Clona el repositorio:

```bash
git clone <URL_DEL_REPO>
```

2. Abre Eclipse EE y selecciona/crea un workspace.

## Importar en Eclipse EE

1. Ve a:

- `File` -> `Import...` -> `Existing Projects into Workspace`

2. Selecciona la carpeta donde clonaste el repo.

3. Asegúrate de importar estos proyectos:

- `inscripcion`
- `inscripcionEJB`
- `inscripcionWeb`

4. Si Eclipse pide configurar facets, selecciona:

- **EAR** para `inscripcion`
- **EJB** para `inscripcionEJB`
- **Dynamic Web Module** para `inscripcionWeb`

## Configurar el servidor en Eclipse

1. En la vista `Servers`:

- `New` -> selecciona tu servidor (por ejemplo WildFly) -> configura el runtime.

2. Agrega los módulos al servidor:

- `inscripcion` (EAR)

## Configurar el DataSource `java:/inscripcionDS`

En tu servidor debes crear un datasource JTA con nombre JNDI `java:/inscripcionDS`.

- **Driver JDBC**: depende del motor de BD (PostgreSQL/MySQL/etc.).
- **URL/usuario/clave**: según tu entorno.

Recomendación: configúralo en el servidor (Admin Console o CLI) y reinicia.

## Ejecutar

1. Publica el EAR en el servidor desde la vista `Servers`.
2. Abre la aplicación en el navegador.

## Notas de desarrollo

- Este repositorio incluye los metadatos de Eclipse (`.project`, `.classpath`, `.settings`) para facilitar la importación.
- Los artefactos compilados (`build/`) están ignorados por Git.
