Algoritmo Ejercicio_28
	Definir dividendo, divisor Como Entero
	Escribir "ingrese dos numeros"
	leer dividendo, divisor
	Si divisor = 0 entonces
		Escribir "el divisor no puede ser 0"
		Sino
			division(dividendo, divisor)
		FinSi
FinAlgoritmo

SubProceso division (dividendo Por valor, divisor por valor)
	Definir cociente, resto Como Entero
	cociente = 0
	Mientras dividendo >= divisor Hacer
		dividendo = dividendo - divisor
		cociente = cociente + 1
	FinMientras
	resto = dividendo
	Escribir "el resto es: ", resto, " el cociente es: " ,cociente  
	FinSubProceso
	