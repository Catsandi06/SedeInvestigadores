# Sede de Investigadores

Proyecto de Java para la asignatura de Programación de 1º DAM.

## Descripcion

Aplicacion que simula una sede de investigadores. Hay tres tipos: matematicos, biologos y quimicos. Cada uno tiene su propio comportamiento al trabajar y biologos y quimicos pueden hacer trabajo dual entre ellos.

## Estructura del proyecto

```
SedeInvestigadores/
├── src/
│   └── net/salesianos/
│       ├── App.java
│       ├── investigador/
│       │   ├── Investigador.java
│       │   ├── matematico/
│       │   │   └── Matematico.java
│       │   ├── biologo/
│       │   │   └── Biologo.java
│       │   └── quimico/
│       │       └── Quimico.java
│       ├── trabajodual/
│       │   └── TrabajoDual.java
│       └── gestorficheros/
│           └── GestorFicheros.java
├── lib/
└── .vscode/
```

## Como ejecutarlo

1. Abrir la carpeta en Visual Studio Code
2. Tener instalado el Extension Pack for Java
3. Darle al boton de Run en App.java o F5

Tambien se puede compilar desde terminal:

```bash
javac -d bin -sourcepath src src/net/salesianos/App.java
java -cp bin net.salesianos.App
```

## Clases

- **Investigador** - clase abstracta con los atributos y metodos comunes
- **Matematico** - trabaja con matrices 3x3
- **Biologo** - investiga especimenes en una lista
- **Quimico** - trabaja con elementos de una formula
- **TrabajoDual** - interfaz para el trabajo colaborativo entre biologo y quimico
- **GestorFicheros** - guarda y lee los datos en un fichero txt

## Autor

catsandi06
