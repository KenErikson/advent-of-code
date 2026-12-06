

inputs = [
'''#...#
.....
.....
.....
#...#''',
'''#.###
.##.#
##.##
.#.#.
.##.#''',
'''#...#
.....
..#.#
.....
#.#.#''',
'''#...#..
.......
..#...#
.......
#...#..
.......
..#...#''',
'''#.#.#
.....
#.#.#
.....
#.#.#''',
'''#####
#####
#####
#####
#####'''
]

inputs = [open('./input.txt').read()]

expected = [1,1,2,2,5,30]
# expected = [-1]

# print(inputs)
def count_squares(matrix):

    row_count = len(matrix)
    col_count = len(matrix[0])

    square_count = 0

    for i in range(row_count - 1):
        for j in range(col_count - 1):
            if matrix[i][j] == 1:
                try_range = min(col_count-j,row_count-i)
                for tst in range(try_range):
                    print("try")
                    print(tst)
                    print("i - " + str(i))
                    print("j - " + str(j))
                    if tst > 0 and matrix[i+tst][j] == 1 and matrix[i][j+tst] == 1 and matrix[i+tst][j+tst]==1:
                        square_count += 1
                        print("added one at " + str(i) + "," + str(j))

    return square_count

for pattern_i in range(len(inputs)):
    print(inputs[pattern_i])
    patterns = inputs[pattern_i].splitlines()

    matrix = []
    row_count = len(patterns)
    col_count = len(patterns[0])

    for i in range(row_count):
        matrix.append([])
        for j in range(col_count):
            matrix[i].append( 1 if patterns[i][j] == '#' else 0)

    print(matrix)

    square_count = count_squares(matrix)

    print("square_count: %d - expected: %d" % (square_count, expected[pattern_i]))
