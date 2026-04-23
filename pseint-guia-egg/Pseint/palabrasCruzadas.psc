Algoritmo palabrasCruzadas
	
	
	Definir matriz, palabra Como Caracter
	Definir fila, columna, op, filaIng Como Entero
	/// vector, matrix, programa, subprograma, subproceso, variable, entero, para, mientras
	
	
	
	
	
	Repetir
		Escribir "Ingrese una de las opciones"
		Leer op
		Segun op Hacer
			1:
				Escribir "Ingrese el valor de los indices de la matriz"
				Leer fila, columna
				
				Dimension matriz(fila,columna)
				
				inicializarMatriz(matriz,fila,columna)
			2:
				imprimirMatriz(matriz,fila,columna)
			3:
				
				Repetir
					
					Escribir "Ingrese la palabra"
					Leer palabra
					Escribir "Ingrese la fila donde quiera colocarla"
					Leer filaIng
					
				Hasta que  Longitud(palabra) <= columna y filaIng <= fila
				
				agregarPalabra(matriz,palabra,filaIng,columna)
			4:
				// buscarR: Esta función buscará la primera letra 'R' en una fila determinada
				// de la matriz y devolverá su posición. Recibirá como parámetros la matriz 
				// donde se buscará la letra 'R' y el número de fila en el que se buscará.
				
				buscarR(matriz)
			5:
				// acomodarPalabra
				
		FinSegun
		
	Hasta Que op = 6
	
	
	
	
	
	
	
	
	
FinAlgoritmo

SubProceso inicializarMatriz(matriz,fila,columna)
	Para i=0 Hasta fila-1 Hacer
		Para j=0 Hasta columna-1 Hacer
			matriz(i,j) = "*"
		FinPara
	FinPara
FinSubProceso


SubProceso imprimirMatriz(matriz,fila,columna)
	Para i=0 Hasta fila-1 Hacer
		Para j=0 Hasta columna-1 Hacer
			Escribir '|', matriz[i,j], '|' Sin Saltar
		FinPara
		Escribir ''
	FinPara
FinSubProceso

SubProceso agregarPalabra(matriz,palabra,filaIng,columna)
	
	Para i = 0 Hasta columna-1
		Si Subcadena(palabra,i,i) <> "" Entonces
			matriz[filaIng,i] = Subcadena(palabra,i,i)
		SiNo
			matriz[filaIng,i] = "*"
		FinSi
	FinPara
	
FinSubProceso

Funcion resultado<-buscarR(matriz,fila,columna)
	Definir resultado, cont Como Entero
	cont = 0
	Mientras cont < columna Hacer
		Si Mayusculas(matriz(fila,cont)) = "R" Entonces
			resultado = cont
			cont <- columna
		Sino cont = cont+1
		FinSi
	FinMientras
	
FinFuncion

SubProceso acomodarPalabra(matriz,fila,columna)
	Definir columnaR, despla Como Entero
	
	columnaR = trunc(columna/2)
	
	Para i = 0 Hasta fila-1 Hacer
		Si columnaR < buscarR(matriz,i,columna)
			columnaR = buscarR(matriz,i,columna)
		FinSi
	FinPara
	
	Para i = 0 hasta fila-1 Hacer
		despla = columnaR - buscarR(matriz,i,columna)
		Si despla > 0 Entonces
			Para j = 0 Hasta columna-1 Hacer
				
				
				
			FinPara
		FinSi
		
		
	FinPara
FinSubProceso
