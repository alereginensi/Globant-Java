Algoritmo reciclajeBotellas
	Definir contadorInicioSesion, opcionMenu, cantidadBotellas, precioFinal, saldo, i, precioBotella, pesoBotella Como Entero
	Definir usuario, contrasenia, agregarAlSaldo, agregarMasBotellas Como Caracter
	Definir login Como Logico
	login = Falso
	contadorInicioSesion = 0
	opcionMenu = 0
	saldo = 0
	Escribir "Ingrese su nombre de usuario: "
	Leer usuario
	Si usuario == "Albus_D" Entonces
		Mientras !login Y contadorInicioSesion < 3 Hacer
			Escribir "Ingrese su contraseña: "
			Leer contrasenia
			Si contrasenia == "caramelosDeLimon" Entonces
				login = Verdadero
				Escribir "Inicio de sesion correcto"
			SiNo
				contadorInicioSesion = contadorInicioSesion + 1
				Escribir "Contraseña incorrecta"
			FinSi
		FinMientras
	SiNo
		Escribir "El usuario es incorrecto"
	FinSi
	Si login Entonces
		Repetir
			Escribir "________Menu de Opciones_________"
			Escribir "1. Ingresar botellas"
			Escribir "2. Consultar saldo"
			Escribir "3. Salir"
			Leer opcionMenu
			Segun opcionMenu Hacer
				caso 1:
					precioBotella = 0
					precioFinal = 0
					pesoBotella = 0
					Repetir
						Escribir "Ingrese la cantidad de botellas a reciclar: "
						Leer cantidadBotellas
						Para i = 1 Hasta cantidadBotellas Hacer
							pesoBotella = Aleatorio(100, 3000)
							Escribir "Peso de botella ", i, ": ", pesoBotella
							Si pesoBotella <= 500 Entonces
								precioBotella = 50
							FinSi
							Si pesoBotella <= 1500 y pesoBotella > 500 Entonces
								precioBotella = 125
							FinSi
							Si pesoBotella > 1500 Entonces
								precioBotella = 200
							FinSi
							precioFinal = precioFinal + precioBotella
						FinPara
						Escribir "El precio total de las botellas ingresadas es: ", precioFinal
						Escribir "¿Desea agregar mas botellas? s/n"
						Leer agregarMasBotellas
					Mientras Que agregarMasBotellas == "s"
					Escribir "¿Desea agregar el total a su saldo? s/n"
					Leer agregarAlSaldo
					Si agregarAlSaldo == "s" Entonces
						saldo = saldo + precioFinal
						Escribir "Saldo añadido exitosamente"
					SiNo
						Escribir "Devolviendo material..."
					FinSi
				caso 2: 
					Escribir "Su saldo actual es: ", saldo
				caso 3:
					Escribir "Gracias por usar el sistema"
				De Otro Modo:
					Escribir "Opcion incorrecta. La opcion debe ser 1, 2 ó 3"
			FinSegun
		Mientras Que opcionMenu <> 3
	SiNo
		Escribir "Limite de intentos alcanzado"
	FinSi
FinAlgoritmo
