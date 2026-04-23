//Crea una función que determine si un número ingresado por el usuario es primo. 
// Un número es primo si solo es divisible por 1 y por sí mismo 
// (por ejemplo: 2, 3, 5, 7, 11, 13, 17, etc.) . Recuerda nombrar y guardar tu algoritmo.

Algoritmo verPrimo
	Definir num Como Entero
	Definir pri Como Logico
	Escribir "Buenos días, dame un número, y te digo si es o no primo "
	Leer num
	Si esPrimo(num) Entonces
		Escribir "El número " num " es primo"
	SiNo
		Escribir "El número " num " no es primo"
	Fin Si
FinAlgoritmo

Funcion primo <- esPrimo (num)
	Definir primo, bandera Como Logico
	bandera = Falso
	Definir cont Como Entero
	cont = 2
	Si num == 1  Entonces
		bandera = Verdadero
		primo = Falso
	SiNo
		Mientras cont < num Y no bandera Hacer
			Si cont MOD num == 0 Entonces
				primo = Falso
				bandera = Falso
			SiNo
				primo = Verdadero
			Fin Si
			cont = cont + 1
		Fin Mientras
	Fin Si
Fin Funcion