Algoritmo actividad3
	Definir i, num2, num3 Como Real
	num2 = 0
	num3 = 0
	
	Para i = 1 Hasta 100 Hacer
		Si (i mod 2) = 0 Entonces
			num2 = num2 +1
		Fin Si
		Si (i mod 3) = 0 Entonces
			num3 = num3 +1
		Fin Si
	Fin Para
	
	Escribir "Cantidad de multiplos de 2: ", num2
	Escribir "Cantidad de multiplos de 3: ", num3
FinAlgoritmo