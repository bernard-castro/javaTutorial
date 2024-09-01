package annotations;

import java.util.ArrayList;
import java.util.Date;

//1. unused imports warning suppressed by 
//@SuppressWarnings("unused")

//2. The serializable class SuppressWarningDemo does 
//not declare a static final serialVersionUID field 
//of type long warning suppressed by 
//@SuppressWarnings("serial")

@SuppressWarnings({
    "unused", "serial"
})
public class SuppressWarningDemo extends Exception {

    //3. finally block does not complete normally
    //warning suppressed by @SuppressWarnings("finally")

    @SuppressWarnings("finally")
    public static void main(String[] args) {

        //4. The constructor Date(int, int, int) is deprecated
        // warning suppressed by @SuppressWarnings("deprecation")  

        @SuppressWarnings("deprecation")
        Date date = new Date(2012, 8, 20);

        //5. ArrayList is a raw type. References to generic type 
        // ArrayList<e> should be parameterized warning suppressed
        // by @SuppressWarnings("rawtypes")  

        @SuppressWarnings("rawtypes")
        ArrayList list = new ArrayList();

        try {

        } finally {
            return;
        }

    }

}