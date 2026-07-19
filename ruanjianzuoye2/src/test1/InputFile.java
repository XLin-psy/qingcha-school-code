package test1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringTokenizer;

public class InputFile {
    private String[] stringArray;
    private ArrayList<String> arrayList; // 明确泛型类型为String

    public String[] input(String file) {
        arrayList = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();
            while (line != null) {
                StringTokenizer tokenizer = new StringTokenizer(line);
                while (tokenizer.hasMoreTokens()) {
                    String tk = tokenizer.nextToken();
                    arrayList.add(tk);
                }
                line = reader.readLine();
            }
            reader.close(); // 关闭BufferedReader
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            System.out.println(ex.toString());
        } catch (IOException exc) {
            exc.printStackTrace();
            System.out.println(exc.toString());
        } finally {
            // 可以在这里添加关闭资源的代码，如果有的话
        }

        // 将ArrayList转换为数组
        stringArray = arrayList.toArray(new String[0]);

        // 对数组进行排序
        Arrays.sort(stringArray);

        return stringArray;
    }
}




