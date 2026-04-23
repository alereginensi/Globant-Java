Algoritmo Ejercicio_30
	//En esta actividad, el objetivo es escribir una función recursiva que calcule la suma de los primeros N enteros. 
	//El programa principal solicitará al usuario un número, y la función recursiva se encargará de calcular la suma hasta ese 
	//número de manera recursiva. Por ejemplo, si el usuario ingresa 5, el programa calculará la suma de 1 + 2 + 3 + 4 + 5 utilizando recursividad.
	Definir  N Como Entero
	Repetir
		Escribir "Ingresar un número para realizar la sumatoria:"
		Leer N
	Mientras Que N<1
	
	Escribir "La sumatoria de los primeros " N " es : " SUMA(N)
FinAlgoritmo

Funcion respuesta = SUMA (N)
	Definir respuesta Como Entero
	respuesta= 0
	Si N=1 Entonces
		respuesta=1
	SiNo
		respuesta=N+SUMA(N-1)
	FinSi
FinFuncion