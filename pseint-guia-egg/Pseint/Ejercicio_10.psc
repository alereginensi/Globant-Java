Algoritmo Ejercicio_10
	definir tornillos, tornillos2 Como Entero
	Escribir "Cantidad de tornillos sin defectos?"
	Leer tornillos
	Escribir "Cantidad de tornillos defectuosos?"
	Leer tornillos2
	Si tornillos >= 10000 y tornillos2 <= 200 Entonces
		escribir "GRADO 8"
	SiNo
		si tornillos < 10000 y tornillos2 <= 200 Entonces
			escribir "GRADO 6"
		SiNo
			si tornillos < 10000 y tornillos2 > 200 Entonces
				Escribir "GRADO 5"
			SiNo
				si tornillos >= 10000 y tornillos > 200 Entonces
					Escribir "GRADO 7"
				FinSi
			FinSi
		FinSi
	FinSi
	
FinAlgoritmo
