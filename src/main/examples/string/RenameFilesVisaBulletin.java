package string;

import java.io.File;

public class RenameFilesVisaBulletin {

    private static String baseDir = "/Google Drive/tmp/New Offer Letter/Green Card/Visa Bulletin/";
    private static String subDir = "eb";

    private static String[][] monthYear = new String[][]{
            {
                    "january-2011", subDir + "-2011-01.jpg"
            }, {
                    "february-2011", subDir + "-2011-02.jpg"
            }, {
                    "march-2011", subDir + "-2011-03.jpg"
            }, {
                    "april-2011", subDir + "-2011-04.jpg"
            }, {
                    "may-2011", subDir + "-2011-05.jpg"
            }, {
                    "june-2011", subDir + "-2011-06.jpg"
            }, {
                    "july-2011", subDir + "-2011-07.jpg"
            }, {
                    "august-2011", subDir + "-2011-08.jpg"
            }, {
                    "september-2011", subDir + "-2011-09.jpg"
            }, {
                    "october-2011", subDir + "-2011-10.jpg"
            }, {
                    "november-2011", subDir + "-2011-11.jpg"
            }, {
                    "december-2011", subDir + "-2011-12.jpg"
            }, {
                    "january-2012", subDir + "-2012-01.jpg"
            }, {
                    "february-2012", subDir + "-2012-02.jpg"
            }, {
                    "march-2012", subDir + "-2012-03.jpg"
            }, {
                    "april-2012", subDir + "-2012-04.jpg"
            }, {
                    "may-2012", subDir + "-2012-05.jpg"
            }, {
                    "june-2012", subDir + "-2012-06.jpg"
            }, {
                    "july-2012", subDir + "-2012-07.jpg"
            }, {
                    "august-2012", subDir + "-2012-08.jpg"
            }, {
                    "september-2012", subDir + "-2012-09.jpg"
            }, {
                    "october-2012", subDir + "-2012-10.jpg"
            }, {
                    "november-2012", subDir + "-2012-11.jpg"
            }, {
                    "december-2012", subDir + "-2012-12.jpg"
            }, {
                    "january-2013", subDir + "-2013-01.jpg"
            }, {
                    "february-2013", subDir + "-2013-02.jpg"
            }, {
                    "march-2013", subDir + "-2013-03.jpg"
            }, {
                    "april-2013", subDir + "-2013-04.jpg"
            }, {
                    "may-2013", subDir + "-2013-05.jpg"
            }, {
                    "june-2013", subDir + "-2013-06.jpg"
            }, {
                    "july-2013", subDir + "-2013-07.jpg"
            }, {
                    "august-2013", subDir + "-2013-08.jpg"
            }, {
                    "september-2013", subDir + "-2013-09.jpg"
            }, {
                    "october-2013", subDir + "-2013-10.jpg"
            }, {
                    "november-2013", subDir + "-2013-11.jpg"
            }, {
                    "december-2013", subDir + "-2013-12.jpg"
            }, {
                    "january-2014", subDir + "-2014-01.jpg"
            }, {
                    "february-2014", subDir + "-2014-02.jpg"
            }, {
                    "march-2014", subDir + "-2014-03.jpg"
            }, {
                    "april-2014", subDir + "-2014-04.jpg"
            }, {
                    "may-2014", subDir + "-2014-05.jpg"
            }, {
                    "june-2014", subDir + "-2014-06.jpg"
            }, {
                    "july-2014", subDir + "-2014-07.jpg"
            }, {
                    "august-2014", subDir + "-2014-08.jpg"
            }, {
                    "september-2014", subDir + "-2014-09.jpg"
            }, {
                    "october-2014", subDir + "-2014-10.jpg"
            }, {
                    "november-2014", subDir + "-2014-11.jpg"
            }, {
                    "december-2014", subDir + "-2014-12.jpg"
            }, {
                    "january-2015", subDir + "-2015-01.jpg"
            }, {
                    "february-2015", subDir + "-2015-02.jpg"
            }, {
                    "march-2015", subDir + "-2015-03.jpg"
            }, {
                    "april-2015", subDir + "-2015-04.jpg"
            }, {
                    "may-2015", subDir + "-2015-05.jpg"
            }, {
                    "june-2015", subDir + "-2015-06.jpg"
            }, {
                    "july-2015", subDir + "-2015-07.jpg"
            }, {
                    "august-2015", subDir + "-2015-08.jpg"
            }, {
                    "september-2015", subDir + "-2015-09.jpg"
            }, {
                    "october-2015", subDir + "-2015-10.jpg"
            }, {
                    "november-2015", subDir + "-2015-11.jpg"
            }, {
                    "december-2015", subDir + "-2015-12.jpg"
            }, {
                    "january-2016", subDir + "-2016-01.jpg"
            }, {
                    "february-2016", subDir + "-2016-02.jpg"
            }, {
                    "march-2016", subDir + "-2016-03.jpg"
            }, {
                    "april-2016", subDir + "-2016-04.jpg"
            }, {
                    "may-2016", subDir + "-2016-05.jpg"
            }, {
                    "june-2016", subDir + "-2016-06.jpg"
            }, {
                    "july-2016", subDir + "-2016-07.jpg"
            }, {
                    "august-2016", subDir + "-2016-08.jpg"
            }, {
                    "september-2016", subDir + "-2016-09.jpg"
            }, {
                    "october-2016", subDir + "-2016-10.jpg"
            }, {
                    "november-2016", subDir + "-2016-11.jpg"
            }, {
                    "december-2016", subDir + "-2016-12.jpg"
            },
    };

    public static void main(String args[]) {

        // Make sure path exists and is a directory.
        File f = new File(baseDir + subDir);
        if (!f.isDirectory()) {
            System.out.println("Doesn't exists or not dir: " + baseDir + subDir);
            System.exit(0);
        }
        RenameFilesVisaBulletin obj = new RenameFilesVisaBulletin();
        obj.recurse(new File(baseDir + subDir));

    }

    private void recurse(File dirfile) {
        String contents[] = dirfile.list();
        for (int i = 0; i < contents.length; i++) //For each child...
        {
            File child = new File(dirfile, contents[i]);
            if (child.isDirectory()) {
                recurse(child); //Recurse if dir
            }
            if (child.isFile()) {
                this.renameFile(child);
            }
        }
    }

    private void renameFile(File child) {
        String parent = child.getParent();
        String filename = child.getName();

        for (int i = 0; i < monthYear.length; i++) {
            if (filename.contains(monthYear[i][0])) {
                File dest = new File(parent, monthYear[i][1]);
                child.renameTo(dest);
                break;
            }
        }
    }

}