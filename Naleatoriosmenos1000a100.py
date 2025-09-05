import random

# Definir el rango
rango = 1000

# Generar 10 números aleatorios entre -1000 y 1000
for i in range(10):
    numero = random.randint(-rango, rango)
    print("Número generado:", numero)
