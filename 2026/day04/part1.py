
input = "./example.txt"
# input = "./input.txt"



input_open = open(input).read().splitlines()

#print(input_open)

def get_instruction_count( inpt ):
    ins_count = 0

    print(inpt)

    length = len(inpt)

    char_set = set()
    for char in inpt:
        if char != '?':
            char_set.add(char)

    print( "ins_count: %d" %(ins_count))
    return ins_count

expected = [1 , 1, 2 , 3 , 2 , 5]

res = 0
for i in range(len(input_open)):

    res += get_instruction_count( input_open[i] )
    print( "expected: %d" % (expected[i]) )

print("res: %d expected: %d" % (res,sum(expected)))
