
import java.io.FileReader;
import java.io.FileWriter;

class FileRW {

    public static void main(String[] args) {

        String inputReaderPath = "D:\\FileStream\\InputReader.txt";
        String outputWriterPath = "D:\\FileStream\\OutputWriter.txt";

        FileReader fr = null;
        FileWriter fw = null;

        try {
            fr = new FileReader(inputReaderPath);
            fw = new FileWriter(outputWriterPath);

            int data;

            while ((data = fr.read()) != -1) {
                fw.write(data);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
                if (fw != null) {
                    fw.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("successfully Completed...");
    }
}
