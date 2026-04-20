# Laboratorio 6 - Java Persistence API (JPA)

## Estructura del proyecto

```
LabJPA/
├── pom.xml                          # Dependencias Maven
├── src/main/
│   ├── java/com/lab/jpa/
│   │   ├── Main.java                # Punto de entrada
│   │   ├── entity/
│   │   │   └── Estudiante.java      # Entidad JPA (modificar según enunciado)
│   │   └── persistence/
│   │       └── EstudianteDAO.java   # Operaciones CRUD
│   └── resources/META-INF/
│       └── persistence.xml          # Configuración JPA / base de datos
```

## Configuración

1. **Base de datos**: Editar `persistence.xml` con tus credenciales:
   - URL, usuario y contraseña de MySQL
   - Cambiar driver si usas otra BD (PostgreSQL, Derby, etc.)

2. **Crear la base de datos**:
   ```sql
   CREATE DATABASE labjpa;
   ```

3. **Compilar y ejecutar**:
   ```bash
   mvn compile
   mvn exec:java -Dexec.mainClass="com.lab.jpa.Main"
   ```

## Dependencias incluidas
- **Jakarta Persistence API 3.1** (especificación JPA)
- **EclipseLink 4.0** (implementación JPA)
- **MySQL Connector 8.3**

## Modificar según el enunciado
- Renombrar/reemplazar `Estudiante.java` con las entidades que pida el lab
- Agregar las clases en `persistence.xml` bajo `<class>`
- Adaptar el `Main.java` con las operaciones requeridas
