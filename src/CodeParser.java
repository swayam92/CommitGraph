import java.io.*;

public class CodeParser {
    public void analyze(String filepath ) throws IOException {

        int total_Lines = 0;
        int find_Number_of_method = 0;;
        int find_Number_of_CLASS = 0; //used to cheek number of clases
        FileReader fr = new FileReader(filepath);
        BufferedReader bf = new BufferedReader(fr);
        {
            String line;
            while ((line = bf.readLine()) != null) {
                // CAN PRINT LINES
                if (line.trim().length() != 0) {
                    total_Lines++;
                }
                if (line.contains("class ")) {
                    find_Number_of_CLASS++;
                }
                if (line.contains("public")) {
                            find_Number_of_method++;
                }
                if (line.contains("private")) {
                    find_Number_of_method++;
                }
                if (line.contains("protected")) {
                    find_Number_of_method++;
                }


            }
        }

        System.out.println("total lines" + total_Lines);
        System.out.println("class" + find_Number_of_CLASS);
        System.out.println("method[IE: public,private or protected" + find_Number_of_method);

        bf.close();
    }
}
