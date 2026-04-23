Algoritmo mayor_numero
	Definir i, size, arr, numeroUsuario Como Entero
	Escribir "Ingrese el tamaño del arreglo: "
	Leer size
	Dimension arr[size]
	
	Para i=0 Hasta size-1
		Escribir "Ingresa el valor " i+1 ": "
		Leer numeroUsuario
		arr[i] = numeroUsuario
	FinPara
	
	Escribir "El mayor número encontrado fue: " numeroMayor(arr, size)
	
FinAlgoritmo

Funcion resultado <- numeroMayor(arr, size)
	Definir aux, i, resultado Como Entero
	aux = arr[0]
	Para i=0 Hasta size-1 
		Si aux < arr[i] Entonces
			aux = arr[i]
		FinSi
	FinPara
	resultado = aux
FinFuncion