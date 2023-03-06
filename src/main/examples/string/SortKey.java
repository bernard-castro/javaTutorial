package string;

public class SortKey {

    /**
     * @param args
     */
    public static void main(String[] args) {
//        String sortKey = "summary.";
//        String sortKey = "summary.name";
//        String sortKey = "details.";
//        String sortKey = "details.updaterId";
        String sortKey = "name";
        // Since "summary.".length() == "details.".length()
        int length = "summary.".length();
        if ((!sortKey.startsWith("summary.") && !sortKey.startsWith("details."))
                || sortKey.length() == length) {
            System.out.println("Not allowed 01");
        }
    }

}
