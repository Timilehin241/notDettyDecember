def print_number(first_petals, second_petals):
    relationship_check = False

    if (first_petals % 2 == 0 and second_petals % 2 == 0) or \  (first_petals % 2 != 0 and second_petals % 2 != 0):

        relationship_check = True

    return relationship_check


flower_number_one = int(input("Enter number of petals on Sarah's flower: "))
flower_number_two = int(input("Enter number of petals on Timmy's flower: "))

if print_number(flower_number_one, flower_number_two):
    print("Yes!!!, they are in love.")
else:
    print("Ooh sorry, they are not in love!!!")
