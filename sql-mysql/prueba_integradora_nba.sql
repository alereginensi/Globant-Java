-- Mostrar el nombre y peso de los diez jugadores que sean pivots (‘C’) y que pesen más de 200 libras, ordenados por peso.

SELECT nombre, peso
FROM jugadores
WHERE posicion = 'C' AND peso > 200
ORDER BY peso
LIMIT 10;

-- Mostrar el nombre de los equipos del este (East).

SELECT nombre
FROM equipos
WHERE conferencia = 'East'
LIMIT 10;

-- Mostrar los equipos donde su ciudad empieza con la letra ‘c’, ordenados por nombre.

SELECT *
FROM equipos
WHERE ciudad LIKE 'c%'
ORDER BY nombre
LIMIT 10;

-- Mostrar los puntos por partido del jugador ‘Pau Gasol’ en la temporada ’04/05′.

SELECT puntos_por_partido
FROM estadisticas e
JOIN jugadores j ON e.jugador = j.codigo
WHERE j.nombre = 'Pau Gasol' AND e.temporada = '04/05';


------------------------------------------------------------------------------------

# Mostrar los diez jugadores con más puntos en toda su carrera con un redondeo de dos decimales.
SELECT j.nombre, ROUND(SUM(e.Puntos_por_partido), 2) AS Puntos_Totales
FROM estadisticas AS e
         INNER JOIN jugadores AS j ON e.jugador = j.codigo
GROUP BY e.jugador
ORDER BY Puntos_Totales DESC
LIMIT 10;

# Mostrar el nombre del equipo, conferencia y división del jugador más alto de la NBA.
SELECT e.nombre,
       e.conferencia,
       e.division,
       j.nombre,
       j.Altura
FROM equipos AS e
         INNER JOIN jugadores AS j ON e.nombre = j.Nombre_equipo
WHERE j.Altura = (SELECT MAX(Altura) FROM jugadores);

# Mostrar los 10 partidos (equipo_local, equipo_visitante y diferencia) con mayor diferencia de puntos.
SELECT p.equipo_local, p.equipo_visitante, ABS(p.puntos_local - p.puntos_visitante) AS Diferencia_de_Puntos
FROM partidos AS p
ORDER BY Diferencia_de_Puntos DESC
LIMIT 10;

# Muestra el nombre del equipo con la mayor diferencia de puntos totales de la temporada: "00/01".
SELECT e.nombre AS Nombre_Equipo, SUM(p.puntos_local - p.puntos_visitante) AS Puntos_Diferencia
FROM equipos AS e
         INNER JOIN partidos AS p ON e.nombre IN (p.equipo_local, p.equipo_visitante)
WHERE
    p.temporada = '00/01'
GROUP BY e.nombre
ORDER BY Puntos_Diferencia DESC
LIMIT 10;

SELECT e.nombre AS Nombre_Equipo,
       SUM(CASE WHEN p.equipo_local = e.nombre THEN p.puntos_local - p.puntos_visitante ELSE p.puntos_visitante - p.puntos_local END) AS Puntos_Totales
FROM equipos AS e
         INNER JOIN partidos AS p ON e.nombre IN (p.equipo_local, p.equipo_visitante)
WHERE
    p.temporada = '00/01'
GROUP BY e.nombre
