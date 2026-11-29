const historyDisplay = document.getElementById("history");
const resultDisplay = document.getElementById("result");
const buttons = document.querySelectorAll(".calBody button");

let currentInput = "";
let previousInput = "";
let operator = null;
let resetInput = false;

resultDisplay.innerText = "0";

// Button events
buttons.forEach((button) => {
    button.addEventListener("click", () => {
        const value = button.innerText.trim();

        if (value === "AC") {
            clearAll();
        }

        else if (value === "DEL") {
            deleteLast();
        }
        else if (value === "%") {
            handlePercentage();
        }

        else if (button.classList.contains("equal")) {
            calculate();
        }

        else if (button.classList.contains("operator")) {
            handleOperator(value);
        }

        else if (
            button.classList.contains("btn") ||
            button.classList.contains("btnzero")
        ) {
            handleNumber(value);
        }
    });
});

function handleNumber(num) {
    if (resetInput) {
        currentInput = "";
        resetInput = false;
    }

    if (num === "." && currentInput.includes(".")) return;

    if (num === ".") {
        if (currentInput === "") {
            currentInput = "0.";
        } else {
            currentInput += ".";
        }
    } else if (currentInput === "" || currentInput === "0") {
        currentInput = num;
    } else {
        currentInput += num;
    }

    updateScreen();
}

function handleOperator(op) {
    if (currentInput === "" && previousInput === "") return;

    if (currentInput === "" && previousInput !== "") {
        operator = op;
        updateScreen();
        return;
    }

    if (previousInput !== "" && operator !== null) {
        calculate();
    }

    previousInput = currentInput;
    currentInput = "";
    operator = op;
    resetInput = false;

    updateScreen();
}

function calculate() {
    if (previousInput === "" || currentInput === "" || operator === null) return;

    const prev = parseFloat(previousInput);
    const current = parseFloat(currentInput);
    let total;

    switch (operator) {
        case "+":
            total = prev + current;
            break;

        case "−":
        case "-":
            total = prev - current;
            break;

        case "×":
        case "*":
            total = prev * current;
            break;

        case "÷":
        case "/":
            if (current === 0) {
                alert("Cannot divide by zero");
                clearAll();
                return;
            }
            total = prev / current;
            break;

        default:
            return;
    }

    total = parseFloat(total.toPrecision(12));

    historyDisplay.innerText = `${previousInput} ${operator} ${currentInput}`;

    currentInput = total.toString();
    previousInput = "";
    operator = null;
    resetInput = true;

    updateScreen();
}

function handlePercentage() {
    if (currentInput === "") return;

    currentInput = (parseFloat(currentInput) / 100).toString();
    resetInput = false;

    updateScreen();
}

function deleteLast() {
    if (resetInput) {
        resetInput = false;
    }

    currentInput = currentInput.slice(0, -1);

    updateScreen();
}

function clearAll() {
    currentInput = "";
    previousInput = "";
    operator = null;
    resetInput = false;

    historyDisplay.innerText = "";
    resultDisplay.innerText = "0";
}

function updateScreen() {
    resultDisplay.innerText = currentInput || "0";

    if (operator !== null && previousInput !== "") {
        historyDisplay.innerText = `${previousInput} ${operator}`;
    }
}