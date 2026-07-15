import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        CodeParser cp =new CodeParser();
        cp.analyze("src/CodeParser.java");
}
}