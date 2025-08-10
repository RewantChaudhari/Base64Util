package com.example.base64.cli;

import com.example.base64.util.Base64Util;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CLI {
    private final PrintStream out;
    private final PrintStream err;

    public CLI(PrintStream out, PrintStream err) {
        this.out = out;
        this.err = err;
    }

    public int run(String[] args) {
        if (args.length == 0) {
            printUsage();
            return 1;
        }

        boolean encode = false;
        boolean decode = false;
        String inputPath = null;
        String outputPath = null;
        String inputString = null;

        List<String> argList = new ArrayList<>();
        for (String a : args) argList.add(a);

        for (int i = 0; i < argList.size(); i++) {
            String a = argList.get(i);
            switch (a) {
                case "-e": case "--encode": encode = true; break;
                case "-d": case "--decode": decode = true; break;
                case "-i": case "--input":
                    if (i + 1 < argList.size()) {
                        inputPath = argList.get(++i);
                    } else {
                        err.println("Missing input value");
                        return 1;
                    }
                    break;
                case "-o": case "--output":
                    if (i + 1 < argList.size()) {
                        outputPath = argList.get(++i);
                    } else {
                        err.println("Missing output value");
                        return 1;
                    }
                    break;
                case "-s": case "--string":
                    if (i + 1 < argList.size()) {
                        inputString = argList.get(++i);
                    } else {
                        err.println("Missing string value");
                        return 1;
                    }
                    break;
                case "-h": case "--help":
                    printUsage();
                    return 0;
                default:
                    err.println("Unknown option: " + a);
                    printUsage();
                    return 1;
            }
        }

        if (encode == decode) { // both false or both true
            err.println("Specify either encode (-e) or decode (-d), but not both.");
            return 1;
        }

        try {
            if (inputString != null) {
                if (encode) {
                    out.println(Base64Util.encodeString(inputString));
                } else {
                    String decoded = Base64Util.decodeToString(inputString);
                    if (decoded == null) {
                        err.println("Failed to decode input (invalid Base64)");
                        return 3;
                    }
                    out.println(decoded);
                }
                return 0;
            }

            if (inputPath != null) {
                Path in = Path.of(inputPath);
                byte[] inBytes = Files.readAllBytes(in);
                if (encode) {
                    byte[] encoded = Base64Util.encodeBytes(inBytes);
                    if (outputPath != null) {
                        Files.write(Path.of(outputPath), encoded);
                    } else {
                        out.write(encoded);
                    }
                } else {
                    byte[] decoded = Base64Util.decodeBytes(inBytes);
                    if (decoded == null) {
                        err.println("Failed to decode input (invalid Base64)");
                        return 3;
                    }
                    if (outputPath != null) {
                        Files.write(Path.of(outputPath), decoded);
                    } else {
                        out.write(decoded);
                    }
                }
                return 0;
            }

            err.println("No input provided. Use -s or -i.");
            return 1;

        } catch (IOException e) {
            err.println("IO error: " + e.getMessage());
            return 2;
        }
    }

    private void printUsage() {
        out.println("Usage: java -jar base64.jar (-e|-d) (-s <string> | -i <inputFile> [-o <outputFile>])\n");
        out.println("  -e, --encode     Encode input to Base64");
        out.println("  -d, --decode     Decode Base64 input");
        out.println("  -s, --string     Use provided string as input (wrap in quotes)");
        out.println("  -i, --input      Input file path");
        out.println("  -o, --output     Output file path (optional; stdout if omitted)");
        out.println("  -h, --help       Show this help message");
    }
}
