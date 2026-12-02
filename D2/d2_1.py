input = open("data.txt").readline().rstrip('\n')
pattern = ["r", "o", "y", "g", "b", "v"]
distance = 0

for char in input:
    distance += 1
    while(distance % len(pattern) != pattern.index(char)):
        distance += 1

print(distance)