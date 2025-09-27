first_number = int(input("Enter a First Score: "))
second_number = int(input("Enter a Second Score : "))
third_number = int(input("Enter a Third Score : "))


Highest = first_number

if Highest < second_number :
	Highest = second_number
if Highest < third_number :
	Highest = third_number
print(Highest)
	