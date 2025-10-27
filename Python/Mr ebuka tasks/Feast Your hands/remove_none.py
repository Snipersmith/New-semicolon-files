unordered_list = [1, None, 3, None, 5]
def get_ordered_list(unordered_list):

	return unordered_list != None


print(list(filter(get_ordered_list,unordered_list)))
	