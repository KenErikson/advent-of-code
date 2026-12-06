import sys

input = open('./input_example.txt').read().splitlines()
# input = open('./input_all.txt').read().splitlines()
input_ints = [int(i) for i in input]

# print(input)

int_map = dict()
for i in input_ints:
    # print(i)
    if int_map.get(i) == None:
        int_map[i] = 1
    else:
        int_map[i] = int_map[i] + 1

# print(int_map)

vals = []
for i in range(3):
    max = 9223372036854775807
    max_key = -1
    for key in int_map.keys():
        if max > int_map[key]:
            max = int_map[key]
            max_key = key
    print(max_key)
    vals.append(max_key)
    int_map.pop(max_key)

res = 1
for i in vals:
    res *= i

print(res)
