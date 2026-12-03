data = [list(line.rstrip("\n")) for line in open("data.txt")]
squares = 0

for x in range(len(data)):
    for y in range(len(data[x])):
        if data[x][y] == "#":
            i = 0
            while(1):
                try:
                    i+=1
                    if data[x][y] == data[x+i][y] == data[x][y+i] == data[x+i][y+i]:
                        squares+=1
                except:
                    break

print(squares)