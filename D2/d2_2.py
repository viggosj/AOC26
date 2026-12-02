input = list(open("data.txt").readline().rstrip('\n'))
pattern = ["r", "o", "y", "g", "b", "v"]
distance = 0

sorted_input = sorted(input, key=lambda x: (list(reversed(pattern))[-1:] + list(reversed(pattern))[:-1]).index(x))

for char in sorted_input:
    distance += 1
    while(distance % len(pattern) != pattern.index(char)):
        distance += 1

print(distance)