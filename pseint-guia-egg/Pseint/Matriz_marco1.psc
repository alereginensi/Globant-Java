Algoritmo matrizCeroUno
	//Desarrolla un programa que genere una matriz de tamaño 5x15. Tu tarea consiste en llenar la matriz con unos y ceros, 
	//donde los 1 ocupan el borde externo de la matriz y los 0 llenarán el área interior.
	Definir matriz,n,m Como Entero
	n=5
	m=15
	Dimension matriz[n,m]
	
	completar(matriz,n,m)
	mostrarr(matriz,n,m)
	
FinAlgoritmo

SubProceso completar(matriz,n,m)
	Definir i,j Como Entero
	
	Para i=0 Hasta n-1 Hacer
		Para j=0 Hasta m-1 Hacer
			Si i==0 O i==n-1 O j==0 O j==m-1 Entonces
				matriz[i,j]=1
			SiNo
				matriz[i,j]=0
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

