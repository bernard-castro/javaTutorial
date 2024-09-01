package write;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

public class Write {

    public static void main(String[] args) throws IOException {

        List<Pair<String, Integer>> mainList = new ArrayList<>();
        mainList.add(Pair.of("2018-10-23", 1));
        writeToFile(mainList, "/dvlpmnt/git/Columbo-Backend/telemetry-analytics-lib/src/main/app/conf/output.txt");
    }

    private static void writeToFile(List<Pair<String, Integer>> mainList, String filePath) throws IOException {
        FileWriter fileWriter = new FileWriter(filePath);
        PrintWriter printWriter = new PrintWriter(fileWriter);
        printWriter.println("Date\tCount");
        for (Pair<String, Integer> pair : mainList) {
            printWriter.printf("%s\t%d", pair.getLeft(), pair.getRight());
        }
        printWriter.close();
    }
}