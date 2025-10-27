def get_all_even_numbers_from_1_to_21(numbers):

	return numbers % 2 == 0
number_check = list(filter(get_all_even_numbers_from_1_to_21,range(1,21)))

print(number_check)