secret = 11

number = int(input("Enter secret code: "))

while number != secret:

    if number > secret:
        print("Guess is too high")

    elif number < secret:
        print("Guess is too low")

    else:
        print("Invalid input")

    number = int(input("Enter secret code: "))

print("Congrats! Guess is correct")
