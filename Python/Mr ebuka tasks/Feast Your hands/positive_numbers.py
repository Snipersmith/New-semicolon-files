numbers = [-2,-1,0,1,2]
def get_positive_numbers(numbers):

	return numbers > 0
print(list(filter(get_positive_numbers,numbers)))
