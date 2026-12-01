file = open("data.txt")

appearances = {}
product = 1

for line in file:
    id = line.rstrip('\n')
    appearances.update({id: (appearances.get(id) or 0) + 1})

for x in range(3):
    min_key = min(appearances, key=lambda key: appearances[key])
    product *= int(min_key)
    appearances.pop(min_key)

print(product)