Algoritmo Ejercicio_29
	Definir  frase como cadena
	Escribir "Ingrese la frase a codificar"
	leer frase
	codificar(frase) 
	
	escribir  frase
FinAlgoritmo

SubProceso codificar (cadesincod por referencia)
	definir contador como entero
	definir codificada como cadena
	codificada =""
	para contador = 0 hasta Longitud(cadesincod)
		
		Segun minusculas(Subcadena(cadesincod,contador,contador)) Hacer
			"a":
				codificada=codificada+"@"
			"e":
				codificada=codificada+"#"
			"i":
				codificada=codificada +"$"
			"o":
				codificada=codificada+"%"
			"u":
				codificada=codificada+"*"	
			De Otro Modo:
				codificada = codificada + Subcadena(cadesincod,contador,contador)
		Fin Segun
		
	FinPara
	cadesincod = codificada
FinSubProceso