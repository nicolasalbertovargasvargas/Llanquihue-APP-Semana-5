# LlanquihueTourApp

## Descripción del proyecto

Sistema de gestión de **guías turísticos** para la agencia **Llanquihue Tour**, ubicada en la Región de Los Lagos. Esta versión corresponde a la **Semana 5 (Experiencia 2)** y es la continuación directa del proyecto desarrollado en la Semana 4, ampliando su organización modular, aplicando composición entre clases, validaciones con manejo de excepciones (try-catch) y operaciones de búsqueda y filtrado sobre una colección `ArrayList`.

El sistema lee los datos de los guías desde un archivo externo (`guias.txt`), construye objetos `Guia` (que a su vez componen un objeto `Ubicacion`), los almacena en una colección dinámica, y permite recorrer, buscar por RUT y filtrar por especialidad o años de experiencia.

---

## Paquetes utilizados y clases implementadas

```
LlanquihueTourApp/
├── src/
│   ├── model/
│   │   ├── Ubicacion.java   → Clase de composición (comuna y región)
│   │   └── Guia.java        → Clase principal: compone Ubicacion, valida RUT
│   ├── util/
│   │   └── Validador.java   → Validaciones reutilizables (RUT, enteros, texto)
│   ├── service/
│   │   └── GestorGuias.java → Lee el archivo, ArrayList<Guia>, búsqueda y filtrado
│   └── app/
│       └── Main.java        → Clase principal: ejecución del sistema
└── resources/
    └── guias.txt            → Datos de los guías (separados por ;)
```

### Relaciones entre clases

- `Guia` **usa composición** con `Ubicacion` (un guía tiene una ubicación)
- `Guia` **usa** la clase utilitaria `util.Validador` para validar su RUT
- `service.GestorGuias` **gestiona** la colección de objetos `Guia`

### Formato del archivo guias.txt

Cada línea representa un guía con el formato:

```
nombre;rut;especialidad;experiencia;comuna;region
```

Ejemplo:

```
Pedro Nahuelpan;14321987-5;Naturaleza;8;Frutillar;Los Lagos
```

---

## Funcionalidades implementadas

1. **Carga de datos:** `GestorGuias.cargarDesdeArchivo()` lee `resources/guias.txt`, separa los campos con `.split(";")`, valida el RUT y los años de experiencia, y crea los objetos `Guia` almacenándolos en un `ArrayList<Guia>`.
2. **Validaciones con try-catch:** `util.Validador.parsearEntero()` captura errores de conversión numérica (`NumberFormatException`) y `GestorGuias.cargarDesdeArchivo()` captura errores de lectura de archivo (`IOException`), evitando que el programa se detenga ante datos corruptos.
3. **Recorrido:** `mostrarTodos()` imprime por consola todos los guías cargados.
4. **Búsqueda:** `buscarPorRut()` busca un guía específico dentro de la colección.
5. **Filtrado:** `filtrarPorEspecialidad()` y `filtrarPorExperiencia()` devuelven sub-listas según la condición indicada.

---

## Instrucciones para ejecutar el programa

### En NetBeans

1. Abre NetBeans IDE.
2. Ve a **File → Open Project** y selecciona la carpeta `LlanquihueTourApp`.
3. Haz clic derecho sobre el proyecto → **Build** (o `F11`).
4. Haz clic derecho sobre el proyecto → **Run** (o `F6`).
5. La salida se mostrará en la consola de NetBeans.

> **Importante:** el archivo `guias.txt` debe estar en la carpeta `resources/` dentro de la raíz del proyecto, ya que `Main` lo lee con la ruta relativa `resources/guias.txt`. NetBeans ejecuta el programa desde la raíz del proyecto por defecto, por lo que esta ruta funciona sin configuración adicional.

### Desde línea de comandos

```bash
# Compilar
javac -d out src/model/Ubicacion.java src/model/Guia.java src/util/Validador.java src/service/GestorGuias.java src/app/Main.java

# Ejecutar (desde la raíz del proyecto, donde está la carpeta resources/)
java -cp out app.Main
```

---

## Autor

- **Nombre:** Nicolás Vargas  
- **Asignatura:** Desarrollo Orientado a Objetos I  
- **Institución:** DuocUC Online  
- **Semana:** 5 – Experiencia 2
