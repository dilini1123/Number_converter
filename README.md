# iCalc Number Converter

A menu-driven Java console application that converts numbers between decimal, binary, octal, hexadecimal and Roman numerals.

## Features

| Converter   | Input               | Output                         |
|-------------|---------------------|--------------------------------|
| Decimal     | Decimal number      | Binary, octal, hexadecimal     |
| Binary      | Binary number       | Decimal, octal, hexadecimal    |
| Octal       | Octal number        | Decimal, binary, hexadecimal   |
| Hexadecimal | Hexadecimal number  | Decimal, binary, octal         |
| Roman       | Decimal or Roman    | Roman or decimal               |

- Checks for invalid digits and lets you try again
- Accepts hexadecimal and Roman input in upper or lower case

## Technologies

- Java
- `Scanner` for user input
- No external libraries

## How to Run

```bash
javac NumberConverter.java
java NumberConverter
```

## Limitations

- Binary input is limited to 10 digits
- Entering text where a number is expected stops the program
- Incorrectly formed Roman numerals (such as `IIII`) are not rejected

## Author

**Dilini** · [@dilini1123](https://github.com/dilini1123)
