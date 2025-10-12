list_numbers = [3, 14, 7, 21, 8]

for i in range(len(list_numbers)):
    check = 0
    while check < len(list_numbers) - 1:
        if list_numbers[check] > list_numbers[check + 1]:  
            list_numbers[check], list_numbers[check + 1] = list_numbers[check + 1], list_numbers[check]
        check += 1

print(list_numbers)