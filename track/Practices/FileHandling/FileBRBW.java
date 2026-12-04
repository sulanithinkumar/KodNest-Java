
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

class FileBRBW {

    public static void main(String[] args) {

        String inputBufferedReaderPath = "D:\\FileStream\\InputBufferedReader.txt";
        String outputBufferedWriterPath = "D:\\FileStream\\OuputBufferedWriter.txt";

        FileReader fr = null;
        FileWriter fw = null;
        BufferedReader br = null;
        BufferedWriter bw = null;

        try {
            fr = new FileReader(inputBufferedReaderPath);
            fw = new FileWriter(outputBufferedWriterPath);
            br = new BufferedReader(fr);
            bw = new BufferedWriter(fw);

            String data;

            while ((data = br.readLine()) != null) {
                bw.write(data);
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            try {
                if (br != null) {
                    br.close();
                }
                if (bw != null) {
                    bw.close();
                }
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

        System.out.println("Successfully Doneeee....");
    }
}
