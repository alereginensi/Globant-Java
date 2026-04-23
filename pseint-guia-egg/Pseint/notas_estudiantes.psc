Algoritmo clasificacion_estudiantes
    Definir notas Como Real
    Definir contadorDeficientes, contadorRegulares, contadorBuenos, contadorExcelentes Como Entero
    Definir i Como Entero
    Dimension notas[100]
	
    contadorDeficientes = 0
    contadorRegulares = 0
    contadorBuenos = 0
    contadorExcelentes = 0
	
    // Generar notas aleatorias entre 0 y 10
    Para i = 0 Hasta 99 Hacer
        notas[i] = Aleatorio(0, 10)
    FinPara
	
    // Clasificar las notas
    Para i = 0 Hasta 99 Hacer
        Segun notas[i] Hacer
            0, 1, 2, 3:
                contadorDeficientes = contadorDeficientes + 1
            4, 5, 6:
                contadorRegulares = contadorRegulares + 1
            7, 8:
                contadorBuenos = contadorBuenos + 1
            9, 10:
                contadorExcelentes = contadorExcelentes + 1
        FinSegun
    FinPara
	
    // Mostrar resultados
    Escribir "Cantidad de estudiantes deficientes: ", contadorDeficientes
    Escribir "Cantidad de estudiantes regulares: ", contadorRegulares
    Escribir "Cantidad de estudiantes buenos: ", contadorBuenos
    Escribir "Cantidad de estudiantes excelentes: ", contadorExcelentes
FinAlgoritmo