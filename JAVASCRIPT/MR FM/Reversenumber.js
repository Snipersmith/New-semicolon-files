let number = "570"
let reversed = ""

for(let index = number.length - 1; index >= 0; index--){
	reversed = reversed + number[index];
}

console.log(reversed);