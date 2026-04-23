Algoritmo diferenciamayor_menor
	Definir vector, num, resta como real
	Definir i, tam Como Entero
	Definir op Como Caracter
	
	Escribir "Ingrese tamaño del vector: "
	Leer tam
	
	Dimension vector[tam]
	
	Escribir "Seleccionar opcion (aleatorio/manual): "
	Leer op
	
	Si op == "aleatorio" Entonces
		Para i <- 0 hasta tam -1 Hacer
			vector[i] <- aleatorio(1, 100)
		FinPara
	SiNo Si op == "manual" Entonces
			Para i <- 0 hasta tam -1 Hacer
				Escribir "Ingrese numero: "
				Leer num
				vector[i] <- num
			FinPara
		FinSi
	FinSi
	
	resta <- numeroMayor(vector, tam) - numeroMenor(vector,tam)
	Escribir "La diferencia entre el numero mayor y el numero menor es: ", resta
FinAlgoritmo

Funcion resultadoMayor <- numeroMayor(vector, tam)
	Definir aux, i, resultadoMayor Como Entero
	aux = vector[0]
	Para i=0 Hasta tam-1
		Si aux < vector[i] Entonces
			aux = vector[i]
		FinSi
	FinPara
	resultadoMayor = aux
FinFuncion

Funcion resultadoMenor <- numeroMenor(vector, tam)
	Definir auxmin, i, resultadoMenor Como Entero
	auxmin = vector[0]
	Para i=0 Hasta tam-1
		Si auxmin > vector[i] Entonces
			auxmin = vector[i]
		FinSi
	FinPara
	resultadoMenor = auxmin
FinFuncion	

