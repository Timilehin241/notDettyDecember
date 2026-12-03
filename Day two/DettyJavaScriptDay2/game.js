const prompt = require("prompt-sync")();

let secret = 11;

let number = Number(prompt("Enter secret code: "));

while (number != secret) {

    if (number > secret) {
        console.log("Guess is too high");
    }

    else if (number < secret) {
        console.log("Guess is too low");
    }

    else {
        console.log("Invalid input");
    }

    number = Number(prompt("Enter secret code: "));
}

console.log("Congrats! Guess is correct");
