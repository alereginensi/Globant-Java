Algoritmo Ejercicio_18
	Definir i, j, num Como Real
	Definir frase como cadena
	
	Escribir "Ingrese un numero:"
	leer num
	
	Para i = 1 Hasta num Con Paso 1 Hacer
		frase = ""
		Para j = 1 Hasta num Con Paso 1 Hacer
			Si (i==1) o (i==num) Entonces
				frase = frase + "*"
			SiNo
				Si (j==1) o (j==num) Entonces
					frase = frase + "*"
				SiNo
					frase = frase + " "
				Fin Si
			Fin Si
		Fin Para
		Escribir frase
	Fin Para
FinAlgoritmo
