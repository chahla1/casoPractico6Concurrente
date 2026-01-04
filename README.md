https://github.com/chahla1/casoPractico6Concurrente.git
#  Sistema de Procesamiento por Lotes - Departamento de Misterios


## Miembros del Grupo
* **Chahla Bouchotroch** 
* **Alberto González Olmedo** 

---

##  Lógica de la Solución
La solución se basa en una arquitectura de procesamiento por lotes (Batch). El sistema lee registros mágicos de una fuente de datos, los procesa mediante lógica de negocio específica (transformación y validación) y los escribe en una base de datos persistente.

### Puntos clave:
* **Chunk Processing:** Los datos se procesan en bloques (chunks) para optimizar el uso de memoria.
* **Tolerancia a fallos:** Se ha configurado el `JobRepository` para permitir la reanudación de trabajos fallidos desde el último punto de control.
* **Monitorización:** Implementación de **Spring Actuator** para supervisar el estado del sistema en tiempo real.

---

##  Archivos de Relevancia

| Archivo | Descripción |
| :--- | :--- |
| `Hechizo.java` | Clase POJO/Entidad que define la estructura de los datos mágicos. |
| `HechizoProcessor.java` | Contiene la lógica de transformación y validación de cada registro. |
| `BatchConfig.java` | Configuración central donde se definen el Job, los Steps, Readers y Writers. |
| `application.properties` | Archivo de configuración para la base de datos H2 y los endpoints de Actuator. |
| `pom.xml` | Archivo de Maven con todas las dependencias necesarias (Spring Batch, Actuator, etc). |

---

##  Cómo ejecutar el proyecto
1. Clonar el repositorio.
2. Abrir en IntelliJ IDEA o cualquier IDE compatible con Maven.
3. Ejecutar la clase principal `SistemaMisteriosApplication.java`.


---

##  Métricas de Éxito
* **Resiliencia:** Capacidad de reanudar trabajos tras un error inesperado.
* **Rendimiento:** Procesamiento concurrente mediante el uso de *chunks*.
* **Trazabilidad:** Logs detallados de cada evento del proceso.
