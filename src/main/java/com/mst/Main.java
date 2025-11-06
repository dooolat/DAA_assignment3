package com.mst;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws IOException {
        // Автоматически собираем все JSON из resources
        Path resourceDir = Paths.get("src/main/resources");
        List<Path> inputFiles = Files.list(resourceDir)
                .filter(p -> p.getFileName().toString().startsWith("assign_3_input_"))
                .filter(p -> p.getFileName().toString().endsWith(".json"))
                .collect(Collectors.toList());

        if (inputFiles.isEmpty()) {
            System.err.println("No input files found in resources!");
            return;
        }

        // Пути для выходных файлов
        Path jsonOut = Paths.get("output.json");
        Path csvOut = Paths.get("summary.csv");

        // Запускаем алгоритмы
        MSTAlgorithms.OutputEnvelope results = MSTAlgorithms.runOnFiles(inputFiles);
        MSTAlgorithms.writeOutput(results, jsonOut, csvOut);

        System.out.println("Done. Results written to: " + jsonOut + " and " + csvOut);
    }
}