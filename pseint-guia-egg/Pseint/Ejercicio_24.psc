Algoritmo Ejercicio_24
	Definir frase,letra como Cadena
	Escribir "Ingrese la frase"
	leer frase
	Escribir  "Ingresa la letra"
	leer letra
	Escribir "la cantidad de veces que aparece ", letra ," en la palabra " , frase ," es: " , Contador(frase,letra)
FinAlgoritmo

Funcion cantidadLetras <- Contador(frase,letra)
	Definir cantidadLetras,i Como Entero
	cantidadLetras=0
	Para i=0 Hasta (Longitud(frase)-1) Hacer
		Si(letra==SubCadena(frase,i,i)) Entonces
			cantidadLetras=cantidadLetras+1
		FinSi
		
	FinPara
FinFuncion