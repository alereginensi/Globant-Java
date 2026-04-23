Algoritmo Matriz_3
	
	Definir i, j, num, aux Como Entero
	Definir matriz Como Entero
	Dimension matriz[5,5]
	
	Para i=0 hasta 4 Hacer
		Para j=0 hasta 4 Hacer
			matriz[i,j] = aleatorio(10,40)
		FinPara
	FinPara
	
	Escribir "Ingresa un número para buscar."
	
	MUESTRA(matriz)
	
	i = 0
	j = 0
	
	leer num
	aux=0
	Para i=0 hasta 4 Hacer
		Para j=0 hasta 4 Hacer
			Si(matriz[i,j]==num) Entonces
				Escribir "El numero existe en la pocicion ", i ," ",j
				aux=aux+1
			FinSi
		FinPara
	FinPara
	
	Si(aux=0) Entonces
		Escribir "No existe el numero"
	FinSi
	
FinAlgoritmo

SubProceso MUESTRA(matriz)
	
	Definir i, j Como Entero
	Para i=0 hasta 4 Hacer
		Para j=0 hasta 4 Hacer
			Escribir matriz[i,j], sin saltar " "
		FinPara
		Escribir ""
	FinPara
	
FinSubProceso