Algoritmo Ejercicio_24
	
	Definir a, b Como Entero
	
	Escribir 'Ingrese dos numeros'
	Leer a, b
	
	intercambioVariables(a, b)
	
	Escribir 'los numeros invertidos son ', a, ' y ', b
	
FinAlgoritmo

SubProceso intercambioVariables (a Por Referencia, b Por Referencia)
	Definir  aux Como Entero
	aux = a
	a = b
	b = aux
FinSubProceso