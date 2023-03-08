package com.java.review.sccadvent.algorithms.fileparser;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.thoughtworks.xstream.XStream;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Collectors;

public class FileParser {
    public static void main(String[] args) {
        FileParser fileParser = new FileParser();
        var scanner = new Scanner(System.in);
        String inputFilePath = fileParser.getInputFilePath(scanner);
        if (Objects.isNull(inputFilePath))
            return;

        String outputFilePath = fileParser.getOutputFilePath(scanner);
        if (outputFilePath.isBlank())
            return;

        int outputFormat = fileParser.getOutputFormat(scanner);
        if (outputFormat == 0)
            return;

        String multiLineInputString = fileParser.readInputFile(inputFilePath);

        fileParser.mapAndPrint(multiLineInputString, outputFormat, outputFilePath);

        System.out.println("Success.");
    }

    private String getInputFilePath(Scanner scanner) {
        // Input file path
        System.out.println("Please enter the input file path.");
        String inputFilePath = scanner.next();
//        String inputFilePath = "/Users/bernard.castro/tmp/input.txt";
        System.out.println("Entered source file path/name: " + inputFilePath);
        if (!Files.exists(Paths.get(inputFilePath))) {
            System.out.println("Not a valid file path. Goodbye.");
            return null;
        }
        return inputFilePath;
    }

    private String getOutputFilePath(Scanner scanner) {
        // Output file path
        System.out.println("Now please enter the output file path.");
        String outputFilePath = scanner.next();
//        String outputFilePath = "/Users/bernard.castro/tmp/output.txt";
        System.out.println("Entered output file path: " + outputFilePath);
        if (!Objects.isNull(outputFilePath) & !outputFilePath.isBlank()) {
            return outputFilePath;
        } else {
            return "";
        }
    }

    private int getOutputFormat(Scanner scanner) {
        System.out.println("Enter 1 for JSON or 2 for XML output format.");
        int outputFormat = scanner.nextInt();
//        int outputFormat = 2;
        System.out.println("Entered output format: " + outputFormat);
        if (outputFormat != 1 && outputFormat != 2) {
            System.out.println("Format not supported. Goodbye.");
            return 0;
        } else {
            return outputFormat;
        }
    }

    private String readInputFile(String inputFilePath) {
        String multiLineInputString = null;
        try {
            multiLineInputString = Files.readString(Paths.get(inputFilePath));
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
        System.out.println("multiLineInputString:\n" + multiLineInputString);
        return multiLineInputString;

    }

    private void mapAndPrint(String multiLineInputString, int outputFormat, String outputFilePath) {
        List<Employee> employees = multiLineInputString.lines()
                .filter(line -> !line.isBlank())
                .map(String::strip)
                .map(line -> mapLineToEmployee(line))
                .collect(Collectors.toList());

        writeToFile(outputFormat, outputFilePath, employees);
    }

    private Employee mapLineToEmployee(String line) {
        Employee employee = new Employee();
        String[] employeeArr = line.split(",");
        employee.setEmployeeId(Integer.parseInt(employeeArr[0]));
        employee.setCompanyName(employeeArr[1].strip());
        employee.setDepartmentName(employeeArr[2].strip());
        Name name = new Name();
        String[] employeeNameArr = employeeArr[3].split(";");
        name.setFirst(employeeNameArr[0].strip());
        if (employeeNameArr.length == 3) {
            String middleName = employeeNameArr[1].strip();
            if (middleName.length() > 0) {
                name.setMiddle(middleName);
            }
            name.setLast(employeeNameArr[2].strip());
        } else {
            name.setLast(employeeNameArr[1].strip());
        }
        employee.setManager(employeeArr[4].strip().toUpperCase().equals("Y"));
        if (employee.isManager()) {
            String[] employeeIdsArr = employeeArr[5].strip().split(";");
            List<Integer> directReportIds = Arrays.stream(employeeIdsArr)
                    .map(Integer::valueOf)
                    .collect(Collectors.toList());
            employee.setDirectReportIds(directReportIds);
        }
        return employee;
    }

    private void writeToFile(int outputFormat, String outputFilePath, List<Employee> employees) {
        String outputString;
        if (outputFormat == 1) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            outputString = gson.toJson(employees);
            System.out.println("json: " + outputString);
        } else {
            XStream xstream = new XStream();
            xstream.alias("employee", Employee.class);
            xstream.alias("name", Name.class);
            outputString = xstream.toXML(employees);
            System.out.println("xml: " + outputString);
        }
        try {
            Files.writeString(Paths.get(outputFilePath), outputString);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
