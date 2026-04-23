Algoritmo sin_titulo
	definir frase,espacio como caracter
	definir i como entero
	espacio=" "
	Escribir "Escribe una frase"
	leer frase
	
	Para i=0 Hasta Longitud(frase) Hacer
		espacio=espacio+ " "+SubCadena(frase,i,i)
	Fin Para
	Escribir "la frase es",espacio
	
	
FinAlgoritmo
