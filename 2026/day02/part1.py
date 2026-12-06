
waypoints = 'roygbv'
# input = ['obbvb','roygbv','vbgyor','vvvvvv']
# expected = [16,11,30,35]
input = [open('./input_all.txt').read().splitlines()[0]]
expected = [-1]

for i in range(len(input)):
    step = 0
    step_char = 'r'
    prev_index = 0
    for char in input[i]:
        print(waypoints)
        # print(char)
        current_index = waypoints.index(char)

        diff = (current_index-prev_index) + (0 if current_index > prev_index else 6)
        step += diff

        print("char: %s - rev_index: %d - current_index: %d - diff: %d - step: %d" % (char, prev_index, current_index, diff, step))
        step_char=char
        prev_index = current_index

    print(str(step) + " - expected: " + str(expected[i]))
