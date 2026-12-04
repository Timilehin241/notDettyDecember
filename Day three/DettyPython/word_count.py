sentence = "My favourite food is rice."
words = sentence.split(" ")
count = 0
for word in words:
    if len(word) > 5:
        count += 1

print("The Words longer than 5 letters in a sentence:", count)

