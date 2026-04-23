Algoritmo Ejercicio_20
	Definir num,contador Como Entero
	Escribir "Ingresa un numero entero de uno o varios digitos"
	Leer num
	contador = 0
	si num = 0 Entonces
		contador = 1
	SiNo
	mientras num > 0 Hacer
		contador = contador +1
		num = trunc(num/10)
	FinMientras
FinSi
	Escribir contador
FinAlgoritmo
