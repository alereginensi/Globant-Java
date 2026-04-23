Algoritmo Ejercicio_27
	
	Definir dias Como Entero
	
	Escribir "Cuántos días queremos calcular la temperatura media?"
	Leer dias
	calculartemp(dias)
	
FinAlgoritmo

SubProceso calculartemp (dias)
	Definir media Como Real
	Definir tempmax, tempmin, cont Como Entero
	cont=1
	
	Mientras cont <= dias Hacer
		Escribir "Ingrese la temperatura max del día: "
		Leer tempmax
		Escribir "Ingrese la temperatura min del día: "
		Leer tempmin
		media = (tempmax+tempmin)/2
		Escribir "La temperatura media del día ", cont " es: ", media
		cont=cont+1
	FinMientras
	
FinSubProceso