# Gestor Bancario

## Descripción

Aplicación desarrollada en Java para la gestión de cuentas bancarias, implementando principios de Programación Orientada a Objetos (POO) y estructuras de datos de la colección de Java.

## Características

* Creación y administración de cuentas bancarias.
* Soporte para cuentas de ahorro y cuentas corrientes.
* Depósitos de fondos.
* Retiros con reglas específicas según el tipo de cuenta.
* Consulta de saldos.
* Búsqueda de cuentas por número de cuenta.
* Cálculo del total de fondos administrados.
* Ordenamiento de cuentas según su saldo.
* Prevención de cuentas duplicadas.
* Manejo de excepciones para entradas inválidas.

## Estructura del proyecto

### CuentaBancaria

Clase abstracta que contiene los atributos y comportamientos comunes de todas las cuentas:

* Número de cuenta.
* Titular.
* Saldo.
* Depósito de fondos.
* Consulta de saldo.
* Método abstracto para retiros.

### CuentaAhorro

Implementa una cuenta que solo permite retiros cuando existen fondos suficientes.

### CuentaCorriente

Implementa una cuenta que permite sobregiros hasta un límite de endeudamiento definido.

### Transferible

Interfaz que define la capacidad de realizar transferencias entre cuentas bancarias.

### GestorBanco

Clase encargada de administrar las cuentas registradas en el sistema.

Permite:

* Agregar cuentas.
* Buscar cuentas.
* Mostrar información de las cuentas.
* Calcular fondos totales.
* Ordenar cuentas por saldo.

## Ejemplo de uso

```java
GestorBanco gestor = new GestorBanco();

gestor.agregarCuenta(
    new CuentaAhorro("Allan", "CA001", 1500)
);

gestor.agregarCuenta(
    new CuentaCorriente("Jeremy", "CC001", 800)
);

gestor.mostrarCuentas();
```

## Conceptos aplicados

* Encapsulamiento.
* Herencia.
* Polimorfismo.
* Abstracción.
* Interfaces.
* Colecciones (`ArrayList`).
* Expresiones Lambda.
* Manejo de excepciones.

## Requisitos

* Java 17 o superior.
* IDE compatible con Java (NetBeans, IntelliJ IDEA o Eclipse).

## Autor
<center>
    <p>ChessDW</p>
</center>
Proyecto desarrollado con fines educativos para reforzar conceptos de Programación Orientada a Objetos en Java.
