list_numbers = [20,45,33,27,42]



def get_list_length(list_numbers):
	count = 0
	for index in list_numbers:
		count += 1
	return count

print(get_list_length(list_numbers))




def get_sum_of_even(list_numbers):
	total = 0 

	for index in list_numbers:
		if index % 2 == 0:
			total += index
	return total

print(get_sum_of_even(list_numbers))




"""def get_sum_of_odd(list_numbers):
	sum = 0
	for lenght in list:
		if lenght % 2 != 1:
			sum += lenght
	return sum

print(get_sum_of_odd(list_numbers))




def get_third_position(list_numbers):
		product = 1
		count = 0
		length = len(list_numbers)
		for item in list:
			count += 1
			if( count % 3 == 0 ):
				product *= item
		return(product)


print(get_third_position(list_numbers))"""


