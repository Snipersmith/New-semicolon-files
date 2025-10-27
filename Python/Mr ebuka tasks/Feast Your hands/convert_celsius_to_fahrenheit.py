celcius = [0,20,37,100]

def get_fahrenheit(celcius):

	return celcius * 1.8 + 32
print(list(map(get_fahrenheit,celcius)))