Algoritmo act_3
	Definir n,vector,i,aux,contador Como Entero
	Escribir "Ingrese el rango del vector"
	contador=0
	Leer n	
	Dimension vector[n]
	
	Para i=0 Hasta n-1 hacer
		vector[i]=Aleatorio(1,25)
	FinPara
	
	Para i=0 Hasta n-1 hacer
		Escribir "El vector quedo como : ", vector[i]," para el lugar : ", i+1
	FinPara
	
	Escribir "Ingrese un numero para buscar en el arreglo"
	Leer aux
	Para i=0 Hasta n-1 hacer
		si(aux ==vector[i])
			Escribir "El numero se encuentra en la poscicion: " , i+1
			contador=contador+1
		FinSi
	FinPara
	
	Si(contador==0)
		Escribir "No existe el numero"
	FinSi
	
FinAlgoritmo