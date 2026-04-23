Algoritmo Matriz_1
	
	Definir i, j Como Entero
	Definir matriz Como Caracter
	Dimension matriz[3,3]
	
	Para i=0 hasta 2 Hacer
		Para j=0 hasta 2 Hacer
			Escribir "Ingrese un valor del tipo caracter para la fila ",i," y la columna ",j
			Leer matriz[i,j]
		FinPara
	FinPara
	
	MUESTRA(matriz)
	
FinAlgoritmo

SubProceso MUESTRA(matriz)
	
	Definir i, j Como Entero
	Para i=0 hasta 2 Hacer
		Para j=0 hasta 2 Hacer
			Escribir matriz[i,j], sin saltar " "
		FinPara
		Escribir ""
	FinPara
	
FinSubProceso