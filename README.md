# Bin2Dec
This little java console project converts a binary number in to a decimal number.

## Features

- Accepts up to 8 binary digits
- Shows a message if anything other than 0 or 1 is entered
- Prints the decimal equivalent

## Getting Started

Requires Java 11 or newer.

```
java Bin2DecProject.java
```

## Example

```
Please type a binary number:
101
Result: 5
```

## How It Works

Each digit represents a power of two. For every 1, the program calculates
the matching power with `Math.pow` and adds it to the total:

101 = 2² + 2⁰ = 4 + 1 = 5

## What I Learned

- Checking the characters of a string with `charAt`
- Reading user input with `Scanner`
- Publishing a project on GitHub using Git

## Credits

Project idea from [app-ideas](https://github.com/florinpop17/app-ideas).
