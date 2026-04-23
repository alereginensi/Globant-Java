Funcion volumen  <- calcularVolumen ( largo, alto, espesor )
	definir volumen Como Real
	volumen=largo*alto*espesor
Fin Funcion

Funcion superficie  <- calcularSuperfice ( largo, alto )
	Definir superficie Como Real
	superficie=(largo*alto)
Fin Funcion

SubProceso calcularPisos
	Escribir "Ingesa ancho"
	Leer ancho
	Escribir "Ingesa largo"
	Leer largo
	definir superficie, piso Como Real
	superficie = calcularSuperfice (ancho, largo)
	piso = superficie*1.10
	Escribir "El piso es:" piso
	
Fin subProceso


SubProceso calcularTecho
	Definir techo, superficie, volumen, cemento, arena, piedra, hierro8, hierro6, largo, alto, espesor Como Real
	
	Escribir "Ingrese el largo: "
	Leer largo
	Escribir "Ingrese el alto: "
	Leer alto
	Escribir "Ingrese el espesor: "
	Leer espesor
	
	superficie <- calcularSuperfice(largo, alto)
	volumen <- calcularVolumen(largo, alto, espesor)
	
	cemento <- superficie * 33
	arena <- volumen * 0.072 //m3
	piedra <- volumen * 0.072 //m3
	hierro8 <- superficie * 7
	hierro6 <- superficie * 4
	
	Escribir "Cemento: ", cemento, " kg"
	Escribir "Arena: ", arena, " m3"
	Escribir "Piedra: ", piedra, " m3"
	Escribir "Hierro del 8: ", hierro8, " m"
	Escribir "Hierro del 6: ", hierro6, " m"
Fin Funcion

SubProceso calcularMuro
	definir espesor Como Entero
	definir largo, alto, superficie Como Real
	
	Repetir
		Escribir "Seleccione espesor (20 o 30)"
		Leer espesor //valida que el ingreso sea una opcion válida
	Mientras Que (espesor <> 20) y (espesor <> 30)
	
	Repetir
		Escribir "Ingrese el Alto:"
		leer alto
	Mientras Que alto < 0
	
	//valida los datos de medida para que sean mayor que 0
	Repetir
		escribir "Ingrese el Largo"
		leer largo
	Mientras Que largo < 0
	
	superficie <- calcularSuperfice ( largo, alto ) // llamado a funcion superficie
	Limpiar Pantalla
	si espesor == 20 Entonces
		Mostrar "para el muro se necesitara: "
		mostrar"-------------------------------------"
		Mostrar superficie * 10.9 , " Kg de cemento"
		Mostrar superficie * 0.09 , " m3 de arena"
		Mostrar superficie * 90 , " Ladrillos"
		mostrar"-------------------------------------"
	SiNo
		Mostrar "para el muro se necesitara: "
		mostrar"-------------------------------------"
		Mostrar superficie * 15.2 , " Kg de cemento"
		Mostrar superficie * 0.115 , " m3 de arena"
		Mostrar superficie * 120 , " Ladrillos"
		mostrar"-------------------------------------"
	FinSi
FinSubProceso

SubProceso calcularContrapisos
	
	definir contrapiso, alto, largo, espesor, cemento, arena, piedra como real
	
	contrapiso = 0
	alto = 0
	largo = 0
	espesor = 0
	cemento = 105
	arena = 0.45
	piedra = 0.9
	
	escribir "Ingresa alto del contrapiso en metros: "
	leer alto
	
	escribir "Ingresa largo del contrapiso en metros: "
	leer largo
	
	escribir "Ingresa espesor del contrapiso en centimetros: "
	leer espesor
	espesor = espesor / 100
	
	contrapiso = calcularVolumen(alto, largo, espesor)
	
	Escribir "El volumen del contrapiso es de ", contrapiso, " m3."
	Escribir "Para construirlo, serán necesarios: "
	escribir cemento * contrapiso, "kgs de cemento."
	escribir arena * contrapiso, "m3 de arena."
	escribir piedra * contrapiso, "m3 de piedra."
	
FinSubProceso

SubProceso calcularViga
	Definir cementoViga, arenaViga, piedraViga, hierro8Viga, hierro4Viga Como real
	Escribir "Ingresa largo"
	largo = 0
	leer largo
	cementoViga = largo*9
	arenaViga = largo*0.02
	piedraViga = largo*0.02
	hierro8Viga = largo*4
	hierro4Viga = largo*3
	Escribir "Materiales necesarios para la viga de: ", largo, " metros, cemento: ", cementoViga, " arena: " ,arenaViga, " piedra: " ,piedraViga " hierro del 8: ", hierro8Viga, " y hierro del 4: ", hierro4Viga
FinSubProceso

SubProceso calcularPintura
	Definir pintura Como Real
	Escribir "Ingresa superficie"
	leer superficie
	pintura = superficie*6
	Escribir "La cantidad de pintura necesaria es: ", pintura, "litros"
FinSubProceso



Subproceso calcularColumna
	Definir cementoColumna, arenaColumna, piedraColumna, hierro10Columna, hierro4Columna Como real
	Escribir "Ingresa Largo"
	leer largo
	cementoColumna = largo*7.5
	arenaColumna = largo*0.016
	piedraColumna = largo*0.016
	hierro10Columna = largo*6
	hierro4Columna = largo*3
	Escribir  "Camento " cementoColumna
	Escribir  "Arena " arenaColumna
	Escribir  "Pieda " piedraColumna
	Escribir  "Hierro " hierro10Columna
	Escribir  "Hierro4 " hierro4Columna
	
FinSubProceso

SubProceso menu
	definir op como entero 
	Repetir
		Escribir "Ingrese la opcion del menu que desea"
		Escribir "1. Calcular muro de ladrillo" 
		Escribir "2. Calcular viga de hormigón "
		Escribir "3. Calcular columnas de hormigón "
		Escribir "4. Calcular contrapisos "
		Escribir "5. Calcular techo "
		Escribir "6. Calcular pisos"
		Escribir "7. Calcular pintura "
		Escribir "8. Calcular iluminación"
		Escribir "9. Salir"
		leer op 
		segun op Hacer
			1:  	
				Escribir "1. Calcular muro de ladrillo" 
				calcularMuro()
			2:
				Escribir "2. Calcular viga de hormigón "
				calcularViga()
			3:
				Escribir "3. Calcular columnas de hormigón "
				calcularColumna()
			4: 
				Escribir "4. Calcular contrapisos "
				calcularContrapisos()
			5:
				Escribir "5. Calcular techo"
				calcularTecho()
			6: 
				Escribir "6. Calcular pisos"
				calcularPisos()
			7:
				Escribir "7. Calcular pintura "
				calcularPintura()
			8:
				Escribir "8. Calcular iluminación"
				calcularIluminacion()
				
			9: 
		FinSegun
		
	Hasta Que op = 9
	
	
FinSubProceso




SubProceso calcularIluminacion
	// 9
	//"calcularIluminacion": Se pedirá al usuario ingresar la superficie de la habitación.
	//La iluminación se calculará multiplicando la superficie por 0.20.
	//Se mostrará el resultado correspondiente a la cantidad mínima de superficie para la iluminación natural,
	//como ventanas y puertas de vidrio. Mostrar el resultado por pantalla.
	definir super Como Real
	Repetir
		Escribir "Ingrese el Ancho:"
		leer alto
	Mientras Que alto < 0
	//valida los datos de medida para que sean mayor que 0
	Repetir
		escribir "Ingrese el Largo"
		leer largo
	Mientras Que largo < 0
	superficie <- calcularSuperfice ( largo, alto ) // llamado a funcion superficie
	Mostrar "La superficie de iluminacion es: " superficie * 0.20
FinSubProceso

Algoritmo CalcularMateriales
	menu()
FinAlgoritmo
