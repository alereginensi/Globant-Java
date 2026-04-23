Algoritmo VoF
	
	Definir num Como Entero
	Definir resultado Como Logico
	
	Escribir "Ingrese un numero para determinar si es par o impar"
	Leer num
	resultado = esImpar (num)
	Escribir resultado
	
FinAlgoritmo

Funcion resultado <- esImpar (num) 
	Definir resultado como LOGICO
	si num MOD 2 == 0 Entonces
		resultado = Falso
	SiNo
		resultado = Verdadero
		
	FinSi
	
FinFuncion