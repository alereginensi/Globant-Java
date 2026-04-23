Algoritmo adn_muestra
	Definir muestra, adn, aux Como cadena
	Definir op, i, j, suma, dim Como Entero
	Definir valido Como Logico
	
	
	Repetir
		Escribir "Ingrese si quiere una una longitud de 9 o 16 caracteres: "
		Leer op
	Mientras Que op <> 9 y op <> 16
	
	si op=9 Entonces
		dim=3
		Dimension muestra[dim,dim]
		Repetir
			Escribir "Ingrese todas las 9 letras A, B, C o D :"
			Leer adn
			si Longitud(adn)==9
				i=0
				Repetir
					aux = Subcadena(adn,i,i)
					valido=verdadero
					Si Mayusculas(aux)<> "A" y Mayusculas(aux)<> "B" y Mayusculas(aux)<> "C" y Mayusculas(aux)<> "D" Entonces
						Escribir "Error en la posicion " i+1
						i=8
						valido = falso
					Fin Si
					i=i+1
				Mientras Que i<8
			FinSi
		Mientras Que 9 <> Longitud(adn) o valido==falso
		
		suma = 0
		Para i=0 Hasta 2 Con Paso 1 Hacer
			Para j=0 Hasta 2 Con Paso 1 Hacer
				muestra[i,j] = Subcadena(adn,suma,suma)
				suma = suma +1
			Fin Para
		Fin Para
	SiNo
		dim=4
		Dimension muestra[dim,dim]
		Repetir
			Escribir "Ingrese todas las 16 letras A, B, C o D :"
			Leer adn
			si Longitud(adn)==16
				i=0
				Repetir
					aux = Subcadena(adn,i,i)
					valido=verdadero
					Si Mayusculas(aux)<> "A" y Mayusculas(aux)<> "B" y Mayusculas(aux)<> "C" y Mayusculas(aux)<> "D" Entonces
						Escribir "Error en la posicion " i+1
						i=15
						valido = falso
					Fin Si
					i=i+1
				Mientras Que i<15
			FinSi
		Mientras Que 16 <> Longitud(adn) o valido==falso
		
		suma = 0
		Para i=0 Hasta 3 Con Paso 1 Hacer
			Para j=0 Hasta 3 Con Paso 1 Hacer
				muestra[i,j] = Subcadena(adn,suma,suma)
				suma = suma +1
			Fin Para
		Fin Para
	FinSi
	
	
	mostrarMatriz(muestra, dim, i, j)
	
	diagola(muestra, dim, i, j)
	
	
	
	
FinAlgoritmo

SubProceso mostrarMatriz(muestra, dim, i, j)
	
	Para i=0 Hasta dim-1 Con Paso 1 Hacer
		Para j=0 Hasta dim-1 Con Paso 1 Hacer
			Escribir muestra[i,j] " " Sin Saltar
		Fin Para
		Escribir ""
	Fin Para
	
FinSubProceso

SubProceso diagola(muestra, dim, i, j)
	Definir aux Como caracter
	Definir diagonalValida Como Logico
	aux = muestra[0,0]
	diagonalValida = Verdadero
	Para i=1 Hasta dim-1 Con Paso 1 Hacer
		si aux <> muestra[i,i] Entonces
			diagonalValida = falso
		FinSi
	Fin Para
	aux = muestra[0,dim-1]
	i=0
	j=dim-1
	Repetir
		si aux <> muestra[i,j] Entonces
			diagonalValida = falso
		FinSi
		i=i+1
		j=j-1
	Mientras Que i<dim-1 y j>0
	
	si diagonalValida Entonces
		Escribir "Diagonal igual"
	SiNo
		Escribir "error"
	FinSi
	
FinSubProceso