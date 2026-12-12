![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Semana 8 - Sumativa 3: Integrando herencia, polimorfismo e interfaces

## Desarrollo Orientado a Objetos I

## Sistema de Gestión de Servicios Turísticos - Llanquihue Tour

## 👤 Autor del proyecto

- **Nombre completo:** Jemima Palma Lillo
- **Carrera:** Analista Programador Computacional
- **Sede:** Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad de la Semana 8 de la asignatura *Desarrollo Orientado a Objetos I*.

Consiste en la continuación del desarrollo del sistema para la agencia de turismo "Llanquihue Tour", utilizando el lenguaje Java y los principios de la programación orientada a objetos.

El objetivo principal es incorporar el uso de **interfaces, herencia, colecciones genéricas e identificación de tipos de objetos mediante `instanceof`**.

Para ello, se implementa la interfaz `Registrable`, que establece el método `mostrarResumen()`, el cual es implementado por las clases `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno`.

Además, se incorpora la superclase `RecursoAgencia`, que permite reutilizar el atributo común `nombre` mediante herencia.

Se utiliza una colección genérica de tipo `ArrayList<Registrable>`, que permite almacenar diferentes tipos de entidades en una misma lista. Mediante un recorrido `for-each` y el uso de `instanceof`, se identifica el tipo de cada objeto y se obtiene información específica de acuerdo con la clase a la que pertenece.

El sistema también mantiene la jerarquía de servicios turísticos desarrollada en las actividades anteriores y permite registrar entidades y visualizar información mediante ventanas gráficas utilizando `JOptionPane`.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 Llanquihue Tour Semana 8/
│
└── src/
    │
    ├── data/
    │   ├── GestorEntidades.java
    │   └── GestorServicios.java
    │
    ├── model/
    │   ├── Registrable.java
    │   ├── RecursoAgencia.java
    │   ├── GuiaTuristico.java
    │   ├── Vehiculo.java
    │   ├── ColaboradorExterno.java
    │   ├── ServicioTuristico.java
    │   ├── RutaGastronomica.java
    │   ├── PaseoLacustre.java
    │   └── ExcursionCultural.java
    │
    └── ui/
        └── Main.java
```

### Clases implementadas

El proyecto contiene once clases y una interfaz.

**1. Registrable**

Es la interfaz que establece el comportamiento común para las entidades registrables. Declara el método `mostrarResumen()`, que devuelve un texto con la información de cada entidad.

**2. RecursoAgencia**

Es la superclase que representa los recursos de la agencia. Contiene el atributo `nombre`, que es heredado por las clases `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno`.

**3. GuiaTuristico**

Es una subclase de `RecursoAgencia` que implementa la interfaz `Registrable`. Incorpora los atributos `idioma` y `especialidad`, y sobrescribe el método `mostrarResumen()` para mostrar la información específica del guía.

**4. Vehiculo**

Es una subclase de `RecursoAgencia` que implementa la interfaz `Registrable`. Incorpora los atributos `patente` y `modelo`, y sobrescribe el método `mostrarResumen()` para mostrar la información correspondiente al vehículo.

**5. ColaboradorExterno**

Es una subclase de `RecursoAgencia` que implementa la interfaz `Registrable`. Incorpora los atributos `servicio` y `empresa`, y sobrescribe el método `mostrarResumen()` para mostrar la información del colaborador externo.

**6. ServicioTuristico**

Es la superclase que representa los servicios turísticos de la agencia. Contiene los atributos comunes `nombre` y `duracionHoras`, heredados por las subclases. Además, implementa el método `mostrarInformacion()`, que devuelve la información general de cada servicio.

**7. RutaGastronomica**

Es una subclase de `ServicioTuristico` que representa las rutas gastronómicas. Hereda los atributos de la clase padre e incorpora el atributo `numeroDeParadas`. Sobrescribe el método `mostrarInformacion()` para incluir la cantidad de paradas de cada ruta.

**8. PaseoLacustre**

Es una subclase de `ServicioTuristico` que representa los paseos lacustres. Hereda los atributos comunes e incorpora `tipoEmbarcacion`. Sobrescribe el método `mostrarInformacion()` para mostrar el tipo de embarcación utilizada.

**9. ExcursionCultural**

Es una subclase de `ServicioTuristico` que representa las excursiones culturales. Hereda los atributos de la clase padre e incorpora `lugarHistorico`. Sobrescribe el método `mostrarInformacion()` para identificar el lugar histórico asociado a la excursión.

**10. GestorEntidades**

Es la clase encargada de gestionar las entidades registrables. Declara una colección `ArrayList<Registrable>`, que permite almacenar distintos tipos de objetos. Implementa el método `agregarEntidad()` para incorporar objetos y `generarResumen()` para recorrer la colección mediante un bucle `for-each`, identificar cada tipo de entidad utilizando `instanceof` y mostrar información específica mediante casting.

**11. GestorServicios**

Es la clase encargada de gestionar los servicios turísticos. Declara una lista `List<ServicioTuristico>` e incorpora cinco objetos de prueba correspondientes a las distintas subclases.

Además, implementa los métodos `cargarServiciosIniciales()`, para crear y agregar los objetos a la colección; `getListaServicios()`, para retornar la lista; y `mostrarServicios()`, para recorrer la colección mediante un bucle `for-each`.

**12. Main**

Es la clase principal encargada de ejecutar el programa. Presenta un menú mediante `JOptionPane` que permite registrar guías turísticos, vehículos y colaboradores externos, visualizar los registros almacenados y consultar los servicios turísticos disponibles.

---

## 🔗 Relaciones entre clases

El proyecto incorpora dos jerarquías de herencia.

La primera corresponde a la superclase `RecursoAgencia`, de la cual heredan las clases `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno`. Estas tres subclases también implementan la interfaz `Registrable`, que establece el método común `mostrarResumen()`.

La segunda corresponde a la superclase `ServicioTuristico`, de la cual heredan las clases `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`.

Además, se aplica el concepto de **polimorfismo** mediante referencias de tipo `Registrable` y `ServicioTuristico`, permitiendo almacenar diferentes objetos dentro de una misma colección genérica.

Se utiliza la sobrescritura de métodos mediante `@Override`, permitiendo que cada clase implemente su propio comportamiento para mostrar la información correspondiente.

Por otra parte, se utiliza `instanceof` para identificar el tipo de entidad almacenada y realizar un casting que permite acceder a sus atributos específicos mediante los Getters.

---

## ⚙️ Funcionalidades implementadas

- Implementación de la interfaz `Registrable`.
- Declaración del método `mostrarResumen()` para las entidades registrables.
- Implementación de la interfaz en las clases `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno`.
- Creación de la superclase `RecursoAgencia` para reutilizar atributos mediante herencia.
- Mantención de la jerarquía de servicios turísticos mediante herencia.
- Implementación de colecciones genéricas `ArrayList<Registrable>` y `List<ServicioTuristico>`.
- Inicialización de las colecciones mediante `ArrayList`.
- Registro de guías turísticos, vehículos y colaboradores externos.
- Incorporación de objetos a la colección mediante el método `add()`.
- Uso de un método para agregar entidades mediante la interfaz `Registrable`.
- Aplicación de un bucle `for-each` para recorrer las colecciones.
- Uso de `instanceof` para identificar los distintos tipos de entidades.
- Aplicación de casting para acceder a información específica de cada clase.
- Generación de un resumen con la información y cantidad de entidades registradas.
- Implementación de cinco servicios turísticos iniciales.
- Sobrescritura de métodos mediante `@Override`.
- Implementación de una interfaz gráfica mediante `JOptionPane` para ingresar y visualizar información.

---

## 🖥️ Ejecución del programa

Al ejecutar la clase `Main`, el sistema presenta un menú principal mediante ventanas gráficas, desde el cual se pueden seleccionar las siguientes opciones:

1. Registrar guía turístico.
2. Registrar vehículo.
3. Registrar colaborador externo.
4. Mostrar registros.
5. Mostrar servicios turísticos.
6. Salir.

Al seleccionar las opciones de registro, el sistema solicita los datos correspondientes y crea los objetos de las respectivas clases.

Los objetos se almacenan en una colección `ArrayList<Registrable>`, permitiendo mantener diferentes tipos de entidades dentro de una misma lista.

Al seleccionar la opción de mostrar registros, el sistema recorre la colección mediante `for-each`, identifica los tipos de objetos utilizando `instanceof` y muestra sus características específicas, junto con la cantidad total de registros de cada categoría.

Además, al seleccionar la opción de servicios turísticos, se visualizan los cinco servicios almacenados en la colección `List<ServicioTuristico>`.

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clonar el repositorio desde GitHub.
2. Abrir el proyecto en IntelliJ IDEA.
3. Verificar que la carpeta `src` contenga los paquetes `data`, `model` y `ui`.
4. Verificar que las clases estén ubicadas en sus respectivos paquetes.
5. Ubicar el archivo `Main.java` dentro del paquete `ui`.
6. Ejecutar el método `main`.
7. Utilizar las opciones del menú para registrar entidades y visualizar la información del sistema.

---

**Repositorio GitHub:** https://github.com/jempalma-ops/Llanquihue-Tour-Semana-8.git
**Fecha de entrega:** 14/12/2026

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Semana 8
