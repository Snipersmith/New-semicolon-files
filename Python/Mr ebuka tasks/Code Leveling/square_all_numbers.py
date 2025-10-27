numbers = [1,2,3,4,5,6,7,8,9,10]
def get_square_of_all_numbers(numbers):
	
	return numbers ** 2
print(list(map(get_square_of_all_numbers,numbers)))