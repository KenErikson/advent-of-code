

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
'''#.###
.##.#
##.##
.#.#.
.##.#''',
'''#######
#######
#######
#######
#######
#######
#######'''
]

inputs = [open('./input.txt').read()]

expected = [1,1,1,1,5,196]
# expected = [1,1,1,1,196]
expected = [-1]
def print_square(matrix,r1,c1,r2,c2,r3,c3,r4,c4):
    row_count = len(matrix)
    col_count = len(matrix[0])



    for row in range(col_count):
        for col in range(row_count):
            if (row == r1 and col == c1) or (row==r2 and col==c2) or (row==r3 and col == c3) or (row==r4 and col == c4):
                print("#",end="")
            else:
                print(".", end="")
        print()




# print(inputs)
def count_squares(matrix):

    row_count = len(matrix)
    col_count = len(matrix[0])

    square_count = 0

    for row in range(col_count - 1):
        for col in range(row_count - 1):

            if matrix[row][col] == 1:
                # print("row:%d col:%d" % (row,col))

                for s1row in range(row_count-row):
                    for s2col in range(col_count-col):
                        if s1row == 0 and s2col == 0:
                            # print("skip")
                            continue

                        if s2col == 0:
                            continue
                        # print("row:%d col:%d s1row:%d s2col:%d" % (row,col,s1row,s2col))
                        if matrix[row+s1row][col+s2col] == 1:
                            botright_row=row+s1row+s2col
                            botright_col=col+s2col-s1row
                            if botright_row>= row_count or botright_col >= col_count:
                                # print("A overflow aborted %d %d" % (botright_row, botright_col))
                                continue
                            if matrix[botright_row][botright_col] == 1:
                                botleft_row = row+s2col
                                botleft_col = col-s1row
                                # print(botleft_col)
                                if botleft_row >= row_count or botleft_col < 0:
                                    # print("B overflow aborted %d %d" % (botleft_row, botleft_col))
                                    continue
                                if matrix[botleft_row][botleft_col] == 1:
                                    square_count += 1
                                    print("SQUARE:square_count:%d row:%d col:%d s1row:%d s2col:%d" % (square_count,row,col,s1row,s2col))
                                    # print_square(matrix,row,col,row+s1row,col+s2col,botleft_row,botleft_col,botright_row,botright_col)

# #######
# #######
# #######
# #######
# #######
# #######
# #######
#
# #.###
# .##.#
# ##.##
# .#.#.
# .##.#

# '''
# #...#
# .....
# .....
# .....
# #...#
# ''',
# '''
# .#...
# ....#
# .....
# #....
# ...#.
# ''',
    return square_count

for pattern_i in range(len(inputs)):
    if pattern_i < len(inputs) -1:
        continue
    print()
    print("=============")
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
