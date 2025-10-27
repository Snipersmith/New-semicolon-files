from functools import reduce


numbers = [1,2,3,4,5]
def get_sum(numbers,number):
	
	return numbers + number
print(reduce(get_sum,numbers))