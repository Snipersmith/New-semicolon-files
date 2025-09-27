first_number = int(input("Enter a First Score: "))
second_number = int(input("Enter a Second Score : "))
third_number = int(input("Enter a Third Score : "))


second_highest = first_number

if  second_number < second_highest:
	second_highest = first_number
if  third_number  > second_highest:
	second_highest = first_number
print(second_highest)
	