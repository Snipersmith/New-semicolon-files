numbers = [1,3,4,6,9,12]
def get_numbers_divisible_by_three(numbers):
	
	return numbers % 3 == 0 

print(list(filter(get_numbers_divisible_by_three,numbers)))