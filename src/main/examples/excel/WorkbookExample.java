package excel;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WorkbookExample {

    static void main(String[] args) {
        File file = new File("");
        FileInputStream fis;
        try {
            fis = new FileInputStream(file);
            Workbook wb = WorkbookFactory.create(fis);
        } catch (EncryptedDocumentException | IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

}
