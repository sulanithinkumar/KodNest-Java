
import java.io.FileInputStream;
import java.io.FileOutputStream;

class Main {

    public static void main(String[] args) throws Exception {

        String inputPath = "D:\\FileStream\\Input.txt";
        String outputPath = "D:\\FileStream\\Output.txt";

        FileInputStream fis = new FileInputStream(inputPath);
        FileOutputStream fos = new FileOutputStream(outputPath);

        int data;

        while ((data = fis.read()) != -1) {
            fos.write(data);
        }

        System.out.println("Successfull...");
        fis.close();
        fos.close();
    }
}
