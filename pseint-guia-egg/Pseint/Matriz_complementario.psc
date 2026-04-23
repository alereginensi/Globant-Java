Algoritmo Matriz_complementario
	Definir i, j, matriz Como Real
	dimension matriz[3,3]
	numAleatorio(matriz)
	Para i=0 hasta 2 Hacer
		Para j=0 hasta 2 Hacer
			escribir sin saltar matriz[i,j], " " 
		FinPara
			escribir " "
	FinPara
	
FinAlgoritmo

SubProceso numAleatorio(matriz Por Referencia)
	definir i, j Como Entero
	Para i=0 hasta 2 Hacer
		Para j=0 hasta 2 Hacer
			matriz[i,j] = Aleatorio(20,40)
			si (i==j) Entonces
				matriz[i,j]= 0
			FinSi
		FinPara
	FinPara
FinSubProceso
