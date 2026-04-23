//Realiza un programa que lea 10 números reales por teclado, 
//los almacene en un arreglo y muestre por pantalla la suma y multiplicación 
//de todos los números ingresados al arreglo.
Algoritmo arregloOperacionesBasicas
	Definir vectorEnteros Como Real
	Definir i como Entero
	Dimension vectorEnteros(10)
	Para i=0 hasta 9 hacer
		Escribir "Ingrese un número para la posición:", i+1
		Leer vectorEnteros[i]
	FinPara
	//Imprimir  los valores
	Escribir "Su vector quedó del siguiente modo: "
	Para i=0 hasta 9 con paso 1 hacer
		//Escribir vectorEnteros[i], " | " sin saltar
	FinPara
	Definir s Como Entero
	s = 0
	i = 0
	//Suma de los números
	Mientras i < 10 Hacer
		s = s + vectorEnteros[i]
		i = i + 1
	Fin Mientras
	Escribir "La suma de los números en tu vector es = " s
	//Multiplicación de los números
	Definir m Como Real
	m = 1
	i = 0
	Mientras i < 10 Hacer
		m = m * vectorEnteros[i]
		i = i + 1
	Fin Mientras
	Escribir "La multiplicación de los números en tu vector es = " m	
FinAlgoritmo