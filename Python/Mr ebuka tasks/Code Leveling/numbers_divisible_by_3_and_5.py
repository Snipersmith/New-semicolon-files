def get_numbers_divisible_by_3_and_5(numbers):

	return numbers % 3 == 0 and numbers % 5 == 0
number_check = list(filter(get_numbers_divisible_by_3_and_5,range(1,51)))

print(number_check)