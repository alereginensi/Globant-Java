Algoritmo vector_verdaderoOFalso
	Definir vector Como logico
	Definir resp como cadena
	Definir i, ver, fals, posv, posf Como Entero
	ver=0
	fals=0
	dimension vector(5), posv(5), posf(5)
	para i=0 hasta 4 Hacer
		Escribir "¿Este valor será verdadero o falso?"
		Leer resp
		resp=Mayusculas(resp)
		Si resp = "VERDADERO" o resp= "V" Entonces
			vector(i)= Verdadero
		sino 
			Si resp= "FALSO" o resp="F" Entonces
				vector(i)= Falso
			FinSi
		FinSi
	FinPara
	Escribir "El vector queda como "
	para i=0 hasta 4 Hacer
		Escribir vector(i), " | " Sin Saltar
	FinPara
	Escribir " "
	para i=0 hasta 4 Hacer
		si vector(i) = verdadero Entonces
			VER= ver+1
			posv(i)= i+1
		SiNo
			fals= fals+1
			posf(i)= i+1
		FinSi
	FinPara
	
	
	Si ver=5 entonces 
		Escribir "Los cinco son verdaderos"
	SiNo
		Si fals=5 Entonces
			Escribir "los cinco son falsos"
		SiNo
			para i=0 hasta 4 Hacer
				Si vector(i)=verdadero Entonces
					Escribir "El vector ", i+1, " es verdadero"
				sino 
					Escribir "El vector ", i+1, " es falso"
				FinSi
			FinPara
		FinSi
	FinSi
FinAlgoritmo
