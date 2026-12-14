# Parque de Fauna

Sistema de consola en Java para registrar, consultar y administrar los animales de un parque.
Usa herencia multinivel, clases abstractas, interfaces, polimorfismo, ArrayList y HashMap.

## Compilación y ejecución
Requiere JDK 17 o superior.

En IntelliJ: abrir la carpeta del proyecto y ejecutar `src/app/Main.java`.

Por terminal, desde la carpeta del proyecto:

    javac -encoding UTF-8 -d out src/app/*.java src/contratos/*.java src/modelo/*.java src/servicios/*.java
    java -cp out app.Main

## Preguntas

**1. ¿Qué ventajas proporciona la herencia multinivel?**
Evita repetir código: lo común va en Animal, lo propio de un grupo en Ave o Mamifero y lo particular en cada especie.

**2. ¿Por qué las capacidades son interfaces?**
Porque no dependen de la familia del animal (un pato y un murciélago vuelan) y una clase puede implementar varias, pero heredar de una sola.

**3. ¿Qué diferencia existe entre extends e implements?**
`extends` hereda atributos y métodos de una clase. `implements` obliga a escribir los métodos que declara una interfaz.

**4. ¿Por qué un animal puede pertenecer a varias colecciones?**
Porque implementa varias interfaces. Las listas guardan referencias al mismo objeto, no copias.

**5. ¿Qué ventaja proporciona el retorno covariante?**
`copia()` devuelve el tipo concreto (por ejemplo Pato), así no hace falta casting.

**6. ¿Por qué usar instanceof antes de un casting?**
Para comprobar que el objeto es de ese tipo y evitar un ClassCastException.

**7. ¿Qué ventajas ofrece HashMap frente a ArrayList al buscar por ID?**
HashMap llega directo por la clave (en promedio, tiempo constante). ArrayList tiene que recorrer los elementos uno por uno.

**8. ¿Cómo incorporar una nueva especie sin modificar las clases existentes?**
Creando una clase nueva que extienda una clase intermedia e implemente sus interfaces. El modelo y ParqueFauna no cambian; solo se agrega la opción de registro en el menú de Main.
