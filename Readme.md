# Base64 Encoder/Decoder

A simple command-line tool to encode and decode Base64 using plain Java.

## Features

- Encode a string or file to Base64.
- Decode a Base64 string or file.
- Read input from files or direct string input.
- Output to file or standard output.

## Usage

```bash
# Encode a string
java -jar base64.jar -e -s "hello world"

# Decode a Base64 string
java -jar base64.jar -d -s "aGVsbG8gd29ybGQ="

# Encode a file and save to output file
java -jar base64.jar -e -i input.txt -o output.b64

# Decode a file and print to stdout
java -jar base64.jar -d -i output.b64
