
import math
input = "./example.txt"
input = "./input.txt"



input_open = open(input).read()

# input_open='''rro??
# ?g
# ?g???
# ??r?????
# ??g?
# ??
# yy?v?o
# ???v
# b?g??
# ?y??v?or
# ????r?o
# ??
# ?????
# ?r??v?r
# '''

input_open = input_open.replace('\n','')

input_open=["a","?a?b??",input_open]
# input_open=["a??a?", "?a?b?"]

#print(input_open)
#
# def gen_option(so_far,rep_try,char_set):

def mappr( st ):
    if len(st) > 1:
        raise Exception("ERRORROORORbbb")
    if len(st) == 0:
        return 'r'
    return st.pop()

def generate_options(inpt, rep_try,char_set):

    set_list = []
    for i in range(rep_try):
        set_list.append(set())

    for i in range(len(inpt)):
        print(rep_try)
        index = i % rep_try
        print("i")
        print(i)
        print("index")
        print(index)

        sett = set_list[index]
        # sett = set()
        char = inpt[i]
        if char == '?':
            print('?')
        elif len(sett) > 0 and char not in sett:
            print("Broke on " + char)
            break
        else:
            set_list[index].add(char)

        if i == len(inpt) - 1:
            print("HERE")
            print(list(map(mappr,set_list) ))
            return list(map(mappr,set_list) )



    return []

def can_repeat(inpt,length,char_list,char_set,rep_try) -> bool:
    options = generate_options(inpt,rep_try,char_set)

    for opt in options:

        if len(opt)>0:
            return True
        print(opt)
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

def get_instruction_count( inpt ) -> int:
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
        # print(i)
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
