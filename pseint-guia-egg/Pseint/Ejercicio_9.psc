Algoritmo Ejercicio_9
	Definir orden, condicional,condicional_2, rodajas Como Caracter
	Escribir "Orden?"
	Leer orden
	Si orden = "te" Entonces
		Escribir "quiere rodajas de limon?"
		Leer rodajas
		Si rodajas = "no" Entonces
			Escribir "Aqui tiene su te solo"
		SiNo
			si rodajas = "si" Entonces
				Escribir "Aqui tiene su te con rodajas de limon"
			FinSi
		FinSi
	FinSi
	Si orden = "cafe" Entonces
		Escribir "Cafe cortado o solo?"
		Leer condicional
		Si condicional = "solo" Entonces
			Escribir "Aqui tiene su cafe solo"
		SiNo
			
		Si condicional = "cortado" Entonces
			Escribir "con leche vegetal o animal"
			Leer condicional_2
			Si condicional_2 = "leche vegetal" Entonces
				Escribir "Aqui tiene si cafe con leche vegetal"
			SiNo
				Si condicional_2 = "leche animal" Entonces
					Escribir "Aqui tiene su cafe con leche animal"
				FinSi
			FinSi
		FinSi
	FinSi
FinSi

		
FinAlgoritmo
