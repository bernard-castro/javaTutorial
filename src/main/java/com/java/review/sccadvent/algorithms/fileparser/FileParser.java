package com.java.review.sccadvent.algorithms.fileparser;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.java.review.sccadvent.algorithms.fileparser.model.Employee;
import com.java.review.sccadvent.algorithms.fileparser.model.Name;
import com.thoughtworks.xstream.XStream;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

public class FileParser {
    public static void main(String[] args) {
        FileParser fileParser = new FileParser();
        var scanner = new Scanner(System.in);

        fileParser.printInstructions();
        String inputFilePath = fileParser.getInputFilePath(scanner);
        if (Objects.isNull(inputFilePath))
            return;

        String outputFilePath = fileParser.getOutputFilePath(scanner);
        if (Objects.isNull(outputFilePath))
            return;

        int outputFormat = fileParser.getOutputFormat(scanner);
        if (outputFormat == 0)
            return;

        scanner.close();

        String multiLineInputString = fileParser.readInputFile(inputFilePath);

        fileParser.mapAndPrint(multiLineInputString, outputFormat, outputFilePath);

        System.out.println("Success.");
    }

    private void printInstructions() {
        System.out.println("########################################");
        System.out.println("Example Inputs");
        System.out.println("\tA. Input file path");
        System.out.println("\t\t/Users/bernard.castro/tmp/input.txt");
        System.out.println("\tB. Output file path");
        System.out.println("\t\t/Users/bernard.castro/tmp/output.txt");
        System.out.println("\tC. Output file format");
        System.out.println("\t\t1 or 2");
        System.out.println("\t\t\t1 - json format");
        System.out.println("\t\t\t2 - xml format");
        System.out.println("########################################");
    }

    private String getInputFilePath(Scanner scanner) {
        // Input file path
        System.out.println("\nPlease enter the input file path.");
        String inputFilePath = scanner.next();
        if (!Files.exists(Paths.get(inputFilePath))) {
            System.err.println("Not a valid file path. Exiting.");
            scanner.close();
            return null;
        }
        return inputFilePath;
    }

    private String getOutputFilePath(Scanner scanner) {
        // Output file path
        System.out.println("\nNow please enter the output file path.");
        String outputFilePath = scanner.next();
        if (!Files.exists(Paths.get(new File(outputFilePath).getParent()))) {
            System.err.println("Directory does not exists. Exiting.");
            scanner.close();
            return null;
        }
        return outputFilePath;
    }

    private int getOutputFormat(Scanner scanner) {
        System.out.println("\nLastly, enter 1 for JSON or 2 for XML output format.");
        int outputFormat = 0;
        try {
            outputFormat = scanner.nextInt();
        } catch (InputMismatchException e) {
            //e.printStackTrace();
            System.err.println("Non integer input. Exiting.");
            scanner.close();
            return outputFormat;
        }
        if (outputFormat != 1 && outputFormat != 2) {
            System.err.println("Only 1 or 2 is allowed. Exiting.");
            scanner.close();
            return 0;
        }
        return outputFormat;
    }

    private String readInputFile(String inputFilePath) {
        String multiLineInputString;
        try {
            multiLineInputString = Files.readString(Paths.get(inputFilePath));
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
        System.out.println("\nmultiLineInputString:\n" + multiLineInputString);
        return multiLineInputString;

    }

    private void mapAndPrint(String multiLineInputString, int outputFormat, String outputFilePath) {
        List<Employee> employees = multiLineInputString.lines()
                .filter(line -> !line.isBlank())
                .map(String::strip)
                .map(this::mapLineToEmployee)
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
        employee.setEmployeeName(name);
        employee.setManager(employeeArr[4].strip().equalsIgnoreCase("Y"));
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
            System.out.println("\njson: " + outputString);
        } else {
            XStream xstream = new XStream();
            xstream.alias("employee", Employee.class);
            xstream.alias("name", Name.class);
            outputString = xstream.toXML(employees);
            System.out.println("\nxml: " + outputString);
        }
        try {
            Files.writeString(Paths.get(outputFilePath), outputString);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
