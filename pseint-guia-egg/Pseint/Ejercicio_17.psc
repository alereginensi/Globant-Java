Algoritmo Ejercicio_18
	Definir i, j, num Como Real
	Definir frase como cadena
	Escribir "ingresar un entero"
	leer num
	
	Para i = num Hasta 1 Con Paso -1 Hacer
		frase = ""
		Para j = i Hasta 1 Con Paso -1 Hacer
			frase = frase + "*"
		Fin Para
		Escribir frase
	Fin Para
FinAlgoritmo