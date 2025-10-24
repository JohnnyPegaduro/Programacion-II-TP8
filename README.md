# TP8 – Interfaces y Excepciones (NetBeans Ant)

Proyecto práctico de Programacion II. Implementa **interfaces** (contratos, herencia multiple de tipo) y **excepciones** (checked/unchecked, try-catch-finally, try-with-resources, throw/throws) con **menu principal**.

## Parte 1 – Interfaces (e-commerce)
- `Pagable` con `calcularTotal()`.
- `Producto` implementa `Pagable`.
- `Pedido` implementa `Pagable` (suma de productos), administra `EstadoPedido` y **notifica** al cliente al cambiar de estado.
- `Pago` y `PagoConDescuento`: `TarjetaCredito` (descuento), `PayPal` (sin descuento).
- `Notificable`: `Cliente` recibe mensajes del `Pedido`.
- Demo: crea productos, calcula total, aplica descuento y procesa pago, cambia estado con notificacion.

## Parte 2 – Excepciones
- **Division segura**: maneja `ArithmeticException` (division por cero).
- **Conversion de cadena**: maneja `NumberFormatException`.
- **Lectura de archivo**: `FileNotFoundException` + `IOException`.
- **Excepcion personalizada**: `EdadInvalidaException` (0..120).
- **try-with-resources**: `BufferedReader` cerrando automaticamente.

## Requisitos
- NetBeans (Ant).  
- JDK 17 recomendado.

## Estructura
```
TP8-Interfaces-Excepciones-NetBeans-Ant/
├── build.xml
├── nbproject/
├── src/
│   └── ar/edu/tup/tp8/
│       ├── Main.java
│       ├── MenuPrincipal.java
│       ├── util/
│       │   └── Input.java
│       ├── ecommerce/
│       │   ├── Pagable.java
│       │   ├── Pago.java
│       │   ├── PagoConDescuento.java
│       │   ├── Notificable.java
│       │   ├── EstadoPedido.java
│       │   ├── Producto.java
│       │   ├── Cliente.java
│       │   ├── Pedido.java
│       │   ├── TarjetaCredito.java
│       │   ├── PayPal.java
│       │   └── DemoInterfacesEcommerce.java
│       └── excepciones/
│           ├── EdadInvalidaException.java
│           └── DemoExcepciones.java
└── README.txt
```

## Como ejecutar
1. Abrir el proyecto en NetBeans.  
2. Ejecutar `Main` (F6).  
3. Usar el **menu** para navegar por las dos partes.

## Ejemplo de salida - Interfaces (e-commerce)
```
-- Parte 1: Interfaces en e-commerce --
Pedido de Mati | items=3 | estado=CREADO | total=$35000.00
Total sin descuento: $35000.00
Total con descuento (TC): $31500.00
Procesando pago con Tarjeta de Mati por $31500.00
[Notificacion a Mati <mati@example.com>] El estado del pedido cambio a: PAGADO
[Notificacion a Mati <mati@example.com>] El estado del pedido cambio a: ENVIADO
```

## Ejemplos de salida – Excepciones

**1) Division segura (ArithmeticException)**
```
-- Parte 2: Ejercicios de Excepciones --
1) Division segura (ArithmeticException)
Ingrese numerador: 10
Ingrese denominador: 0
Error: no se puede dividir por cero.
```

**2) Conversion de cadena (NumberFormatException)**
```
-- Parte 2: Ejercicios de Excepciones --
2) Conversion de cadena a numero (NumberFormatException)
Ingrese un numero entero (texto): hola
Error: el texto no es un entero valido.
```

**3) Lectura de archivo (FileNotFoundException / IOException)**
```
-- Parte 2: Ejercicios de Excepciones --
3) Lectura de archivo (FileNotFoundException)
Ruta del archivo: no_existe.txt
Archivo no encontrado: no_existe.txt (El sistema no puede encontrar el archivo especificado)
```

**4) Excepcion personalizada (EdadInvalidaException)**
```
-- Parte 2: Ejercicios de Excepciones --
4) Excepcion personalizada (EdadInvalidaException)
Ingrese edad (0..120): 130
Edad invalida: La edad debe estar entre 0 y 120.
```

**5) Try-with-resources (BufferedReader)**
```
-- Parte 2: Ejercicios de Excepciones --
5) Try-with-resources (BufferedReader)
Ruta del archivo: ejemplo.txt
(linea 1 del archivo)
(linea 2 del archivo)
...
```

## Notas
- Mensajes en ASCII para evitar problemas de consola con acentos.
- Si usas JDK 8 te puedo preparar una variante con `--release 8`.

## Autor

- Matias Ariel Deluca

