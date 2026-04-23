Algoritmo Matriz_transpuesta
	Definir n, m, matriz, matriz_b como entero
	Escribir "ingresa un numero para n"
	leer n
	Escribir "ingresa un numero para m"
	leer m
	Dimension matriz[n,m], matriz_b[m,n]
	
	aleatorios(matriz,n,m)
	Escribir "asi queda la matriz con num aleatorios"
	mostrarr(matriz,n,m)
	transpuesta(matriz, n, m, matriz_b)
	Escribir "asi queda la matriz transpuesta"
	mostrarr(matriz_b, m,n)
	
FinAlgoritmo

SubProceso aleatorios (matriz, n, m)
	Definir i, j Como Entero
	Para i = 0 hasta n-1 Hacer
		para j = 0 hasta m-1 hacer
			matriz[i,j] = Aleatorio(1,100)
		FinPara
		
	FinPara
FinSubProceso

SubProceso mostrarr (matriz, n, m)
	Definir i, j Como Entero
	Para i = 0 hasta n-1 Hacer
		para j = 0 hasta m-1 hacer
			Escribir Sin Saltar matriz[i,j], " | "
		FinPara
		Escribir " "
	FinPara
FinSubProceso

SubProceso transpuesta (matriz, n, m, matriz_b)
	Definir i, j Como Entero
	Para i = 0 hasta n-1 Hacer
		para j = 0 hasta m-1 hacer
			matriz_b[j,i] = matriz[i,j]
		FinPara
	FinPara
FinSubProceso


