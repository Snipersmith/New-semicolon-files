from functools import reduce


numbers = [2,3,4]
def get_product(numbers,number):
	
	return numbers * number
print(reduce(get_product,numbers))