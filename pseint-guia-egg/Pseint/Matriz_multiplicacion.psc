Algoritmo matrices_multiplicacion
	//Desarrolla un programa que calcule la multiplicación de dos matrices 
	//de enteros de tamaño 3x3. Asegúrate de inicializar las matrices para 
	//evitar tener que ingresar datos desde el teclado. 
	//La multiplicación se almacenará en una tercera matriz, 
	//donde cada elemento será el resultado de multiplicar 
	//los elementos correspondientes en la misma posición de las 
	//matrices A y B. Por ejemplo, el elemento en la posición (0,0) 
	//de la matriz C será el resultado de multiplicar el elemento 
	//en la posición (0,0) de la matriz A con el elemento en la posición (0,0) de la matriz B.
	
	Definir I, A, B, C Como Entero
	Definir n,m,p Como Entero
	n = 2
	Dimension I[n,n], A[n,n], B[n,n], C[n,n]
	
	identidad(I,n)
	inicializarMatrizAleatorio(A,n,n,0,10)
	inicializarMatrizAleatorio(B,n,n,0,10)
	
	Escribir "A = "
	imprimirMatriz(A,n,n)
	Escribir  "B = "
	imprimirMatriz(B,n,n)
	
	multiplicacionMatrices(A,n,n,B,n,C)
	Escribir "el producto de A x B = "
	imprimirMatriz(C,n,n)
	
	
	multiplicacionMatrices(B,n,n,A,n,C)
	Escribir "el producto de B x A = "
	imprimirMatriz(C,n,n)
FinAlgoritmo

SubProceso multiplicacionMatrices(A, n, m, B, p, C)
	// n numero filas de A
	// m numero columnas de A
	// m numero columas de B
	// p numero de columas de B
	// No chequeo que numero de columnas de A sea igual a numero de columnas de B
	// C deberia ser una matriz de n filas x p columnas
	
	Definir C_ij Como Entero
	
	Definir i,j,k Como Entero
	
	Para i = 0 Hasta n-1 Hacer
		Para j = 0 Hasta p-1 Hacer
			C_ij = 0
			Para k = 0 Hasta m-1 Hacer
				C_ij = (A[i,k] * B[k,j]) + C_ij
			FinPara
			C[i,j] = C_ij
		FinPara
	FinPara
	
FinSubProceso


SubProceso inicializarMatrizAleatorio(A Por Referencia, n Por Valor, m Por Valor, min Por Valor, max Por Valor)
	Definir i,j Como Entero
	Para i = 0 Hasta n-1 Hacer
		Para j = 0 Hasta n-1 Hacer
			A[i,j] = Aleatorio(min,max)
		FinPara
	FinPara
FinSubProceso

SubProceso imprimirMatriz(A Por Referencia, n Por Valor, m Por Valor)
	Definir i,j Como Entero
	Para i = 0 Hasta n-1 Hacer
		Escribir "|" Sin Saltar
		Para j = 0 Hasta m-2 Hacer
			Escribir A[i,j], ", " Sin Saltar
		FinPara
		Escribir A[i,j], "|"
	FinPara
FinSubProceso

SubProceso identidad(A Por Referencia, n Por Valor)
	Definir i,j Como Entero
	Para i = 0 Hasta n-1 Hacer
		Para j = 0 Hasta n-1 Hacer
			Si i==j Entonces
				A[i,j] = 1
			SiNo
				A[i,j] = 0
			FinSi
		FinPara
	FinPara
FinSubProceso

