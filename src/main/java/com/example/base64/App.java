package com.example.base64;

import com.example.base64.cli.CLI;

public class App {
    public static void main(String[] args) {
        CLI cli = new CLI(System.out, System.err);
        int exitCode = cli.run(args);
        System.exit(exitCode);
    }
}