data = [list(line.rstrip("\n")) for line in open("data.txt")]
squares = 0

for x in range(len(data)):
    for y in range(len(data[x])):
        i = 0
        while(1):
            try:
                i+=1
                for r in range(i):
                    if data[x][y+r] == data[x+i-r][y] == data[x+r][y+i] == data[x+i][y+i-r] == "#":
                        squares+=1
            except:
                break

print(squares)