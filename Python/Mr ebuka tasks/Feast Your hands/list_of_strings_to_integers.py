string_numbers = ["1", "2", "3"]
def get_list_from_string(string_numbers):
	for index in string_numbers:
		return int(index)

print(list(map(get_list_from_string,string_numbers)))
	