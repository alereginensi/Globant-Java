Algoritmo nombres_cadenas
	Definir i, longitudes Como Real
	Definir personas, nombre Como Caracter 
	Escribir "ingresa el tamano del primer vector"
	Leer i
	Dimension personas[i], longitudes[i]
	
	para i = 0 hasta i-1 Hacer
		Escribir "ingresa un nombre"
		leer nombre
		personas[i] = nombre
		longitudes[i] = Longitud(nombre)
	FinPara
	Para i = 0 hasta i-1 hacer 
		Escribir "el nombre es: ", personas[i], "y la longitud es: ", longitudes[i]
	FinPara
	finAlgoritmo
