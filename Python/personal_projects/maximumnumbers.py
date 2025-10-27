from functools import reduce

numbers = [3,7,2,9,1]

def get_maximum(numbers, number):
	maximum = numbers
	if number > numbers:
		maximum = number
	return maximum
print(reduce(get_maximum,numbers))