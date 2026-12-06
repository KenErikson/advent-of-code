
waypoints = 'roygbv'
start_waypoints = 'rvbgyo'

# input = ['obbvb','roygbv','vbgyor','vvvvvv']
# expected = [16,11,30,35]
# input = [
    # 'rybryb',
    # 'vrvbvg',
    # 'groovyyoyo',
    # 'roygbvroygbvroygbv'
# ]
# expected = [32,33,55,103]
input = [open('./input_all.txt').read().splitlines()[0]]
expected = [-1]


def optimize_input(input):

    optimized = ''

    available = dict()
    print("input: " + input)
    for char in input:
        available[char] = 1 if available.get(char) == None else available[char] + 1

    print(available)


    print("start_chars")
    for char in start_waypoints:
        chars = available.get(char)
        print("char")
        print(char)
        print(chars)
        if chars != None:
            for i in range (chars):
                optimized += char

    print(optimized)
    return optimized

for i in range(len(input)):
    step = 0
    step_char = 'r'
    prev_index = 0

    optimized_input = optimize_input(input[i])

    for char in optimized_input:
        print(waypoints)
        # print(char)
        current_index = waypoints.index(char)

        diff = (current_index-prev_index) + (0 if current_index > prev_index else 6)
        step += diff

        print("char: %s - rev_index: %d - current_index: %d - diff: %d - step: %d" % (char, prev_index, current_index, diff, step))
        step_char=char
        prev_index = current_index

    print(str(step) + " - expected: " + str(expected[i]))
