words = ["cat", "elephant", "tiger", "lion" ]

def get_words_longer_than_five(words):

	for count in words:
		if len(count) > 5:

			return count

print(get_words_longer_than_five(words))