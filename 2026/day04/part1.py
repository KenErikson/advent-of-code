
import math
input = "./example.txt"
input = "./input.txt"



input_open = open(input).read().splitlines()

#print(input_open)
#
# def gen_option(so_far,rep_try,char_set):

def generate_options(pre, rep_try,char_set):
    options = []

    if rep_try <= 1:
        for char in char_set:
            options.append(pre + char)
            # print(pre+char)
        return options

    for char in char_set:
        for opt in generate_options(pre+char,rep_try - 1, char_set):
            options.append(opt)

    return options

def can_repeat(inpt,length,char_list,char_set,rep_try):
    options = generate_options("",rep_try,char_set)

    for opt in options:
        test = ""
        while len(test) < length:
            test += opt

        print(test)
        maybe_true = True
        for i in range(length):

            if inpt[i] != '?' and inpt[i] != test[i]:
                maybe_true = False

        if maybe_true:
            print("truu")
            return True

    return False

def get_instruction_count( inpt ):
    ins_count = 0

    print(inpt)

    length = len(inpt)

    char_list = []
    char_set = set()
    for char in inpt:
        if char != '?':
            char_list.append(char)
            char_set.add(char)

    print(char_list)
    print(char_set)

    if len(char_set) < 2:
        print("early 1" )
        return 1

    for i in range(length + 1):
        if i < len(char_set):
            continue
        print(i)
        if can_repeat(inpt,length,char_list,char_set,i):
            ins_count = i
            break

    print( "ins_count: %d" % (ins_count))
    return ins_count

# expected = [1 , 1, 2 , 3 , 2 , 5]

res = 0
for i in range(len(input_open)):

    res += get_instruction_count( input_open[i] )

print("res: %d expected: %d" % (res,-1))
