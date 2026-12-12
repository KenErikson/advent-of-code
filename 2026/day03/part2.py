

inputs = [
'''#...#
.....
.....
.....
#...#
''',
'''.#...
....#
.....
#....
...#.''',
'''..#..
.....
#...#
.....
..#..''',
'''....#..
.......
#......
.......
......#
.......
..#....
''',
'''#######
#######
#######
#######
#######
#######
#######'''
]

# inputs = [open('./input.txt').read()]

expected = [1,1,1,1,196]
# expected = [-1]

# print(inputs)
def count_squares(matrix):

    row_count = len(matrix)
    col_count = len(matrix[0])

    square_count = 0

    for row in range(col_count - 1):
        for col in range(row_count - 1):

            if matrix[row][col] == 1:
                print("row:%d col:%d" % (row,col))
                for s1row in range(row_count-row-1):
                    for s2col in range(col_count-col-1):
                        print("row:%d col:%d s1row:%d s2col:%d" % (row,col,s1row,s2col))
                        if matrix[row+s1][j+s2] == 1:
                            if matrix[i+s1-s2][j+s2+s1] == 1:
                                if matrix[i-s2][j+s1] == 1:
                                    square_count += 1
                                    print("SQUARE:square_count:%d i:%d j:%d s1:%d s2:%d" % (square_count,i,j,s1,s2))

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
