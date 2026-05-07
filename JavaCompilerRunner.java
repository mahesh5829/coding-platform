package com.code .compiler;

import java.io.*;
import java.nio.file.*;
import java.util.concurrent.*;

public class JavaCompilerRunner {

    public static String runCode(String code) {
        try {

            // 1. Write file
            Path file = Paths.get("Main.java");
            Files.write(file, code.getBytes());

            // 2. Compile safely
            Process compile = new ProcessBuilder("javac", "Main.java")
                    .redirectErrorStream(true)
                    .start();

            String compileOutput = read(compile.getInputStream());
            compile.waitFor();

            if (!compileOutput.isBlank() && compileOutput.contains("error")) {
                return "❌ Compilation Error:\n" + compileOutput;
            }

            // 3. Run (IMPORTANT FIX: working directory)
            ProcessBuilder pb = new ProcessBuilder("java", "Main");
            pb.directory(new File(".")); // 🔥 FIX #1
            pb.redirectErrorStream(true);

            Process process = pb.start();

            // 🔥 FIX #2: NO input lock
            process.getOutputStream().close();

            ExecutorService executor = Executors.newSingleThreadExecutor();

            Future<String> future = executor.submit(() -> read(process.getInputStream()));

            String output;

            try {
                output = future.get(3, TimeUnit.SECONDS);
            } catch (TimeoutException e) {
                process.destroyForcibly();
                return "❌ Time Limit Exceeded";
            }

            process.destroyForcibly();
            executor.shutdown();

            return output.trim().isEmpty() ? "No Output" : output;

        } catch (Exception e) {
            return "Runtime Error: " + e.getMessage();
        }
    }

    private static String read(InputStream inputStream) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            sb.append(line).append("\n");
        }

        return sb.toString();
    }
}