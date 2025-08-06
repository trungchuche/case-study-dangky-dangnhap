package purchase.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {
    public static List<String> readFile(String path) {
        List<String> lines = new ArrayList<String>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) lines.add(line);
        }catch (IOException e){
            System.out.println("File không tồn tại!");
        }
        return lines;
    }
    public static void writeFile(String path, String line) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write(line);
            bw.newLine();
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
