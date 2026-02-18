# Ejercicio ContadorMaps

**Maps: Contador de visitas a páginas
Crea un programa que use un HashMap<String, Integer> para contar cuántas veces se visita cada página
de un sitio web (por nombre de página).
El programa debe:
  • Leer en un bucle nombres de página (por ejemplo: "inicio", "contacto", "productos").
  • Cada vez que se introduce una página:
  o Si no existe en el mapa, se añade con valor 1.
  o Si ya existe, se incrementa su contador.
  • Al escribir "fin" se deja de pedir páginas y se muestran todas con su número de visitas.**

Para hacer este ejercicio voy a utilizar HashMap con clave de String y con valor de Integer, que nos sirve para contar veces de las paginas visitadas.
Obviomente creo un bucle de while, y en este bucle el programa va a leer los datos por teclado. 

El usuario escribe el nombre de la pagina, y si quiere salir de programa, debe escribir 'fin'.
Pasamos la pagina a minusculas, para que el usuario podria poner como quiera la pagina y lo guardamos como variable pagina de String.
Despues, viene una comprobacion, si es la primer vez que el usuario visita la pagina, lo pone al HashMap con el valor 1.
Sino, igualmente pone al HashMap, pero incrementando su valor por 1.

Si la opcion es fin, el programa muestra todas paginas visitadas con sus valores.
