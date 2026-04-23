Algoritmo multiplos
	definir num1, num2 como enteros
	definir resultado Como Logico
	
	Escribir " Ingrese el primer numero"
	leer num1 
	Escribir " Ingrese el segundo numero"
	leer num2
	
	resultado = esMultiplo(num1, num2)
	
	Escribir num1, " es multiplo de ", num2, " ?: ", resultado
FinAlgoritmo


funcion es_multiplo = esMultiplo (num1, num2)
	definir es_multiplo Como logico
	es_multiplo = (num1 mod  num2) == 0
FinFuncion