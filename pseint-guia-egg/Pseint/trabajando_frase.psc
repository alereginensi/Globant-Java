Algoritmo trabajando_frase
	Definir frase, voc,cons Como Caracter
	Definir cont, i, cont2 Como Entero
	Dimension voc[100], cons[100]
	
	Repetir 
		Escribir "Escribe una frase de menos de 100 caracteres"
		leer frase
	Mientras Que Longitud(frase) >= 100
	
	cont = 0
	cont2 = 0
	
	Para i = 0 hasta Longitud(frase)-1 Hacer
		Si Mayusculas(Subcadena(frase, i,i)) = 'A' O Mayusculas(Subcadena(frase, i,i)) = 'E' O Mayusculas(Subcadena(frase, i,i)) = 'I' O Mayusculas(Subcadena(frase, i,i)) = 'O' O Mayusculas(Subcadena(frase, i,i)) = 'U' Entonces
			voc[cont] = Subcadena(frase,i,i)
			cont = cont + 1
		SiNo
			cons[cont2] <- Subcadena(frase, i,i)
			cont2 = cont2 + 1
		FinSi
	FinPara
	ordenAparicion(voc, cons, cont, cont2)
FinAlgoritmo

SubProceso ordenAparicion(voc, cons, cont, cont2)
	Definir i como entero
	Para i = 0 hasta cont-1 Hacer
		Escribir "El valor del vector vocales en la posicion: ",i," es: " ,voc[i]
	FinPara
	Para i = 0 hasta cont2-1 Hacer
		Escribir "El valor del vector consonantes en la posicion: ",i," es: " ,cons[i]
	FinPara
	Escribir "La cantidad de elementos en el vector de vocales es: ", cont
	Escribir "La cantidad de elementos en el vector de consonantes es: ", cont2
FinSubProceso
	