file = open("data.txt")

appearances = {}
product = 1

for line in file:
    id = line.rstrip('\n')
    appearances.update({id: (appearances.get(id) or 0) + 1})

for x in range(3):
    max_key = max(appearances, key=lambda key: appearances[key])
    product *= int(max_key)
    appearances.pop(max_key)

print(product)