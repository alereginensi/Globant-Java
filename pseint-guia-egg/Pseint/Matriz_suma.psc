Algoritmo matriz_suma
	Definir matriz,n,m Como Entero
	n=8
	m=3
	Dimension matriz[n,m]
	completar(matriz,n,m)
	mostrarr(matriz,n,m)
FinAlgoritmo



SubProceso completar(matriz,n,m)
	Definir i,j,valor1 Como Entero
	
	Para i=0 Hasta n-1 Hacer
		valor1=0
		Para j=0 Hasta m-1 Hacer
			Si j<=m-2 Entonces
				matriz[i,j] = Aleatorio(1,100)
				valor1 = valor1+ matriz[i,j]
			SiNo
				matriz[i,j] = valor1
			FinSi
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

