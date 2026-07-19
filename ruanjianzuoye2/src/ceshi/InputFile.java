package ceshi;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class InputFile {
    private String [] stringArray;
    private ArrayList arrayList;

    public  String[] input(String file){
        //从文件中读取文本内容
        arrayList=new ArrayList();
        try{
            BufferedReader reader=new BufferedReader(new FileReader(file));
            String line=reader.readLine();
            while(line!=null){
                StringTokenizer tokenizer=new StringTokenizer(line);
                while(tokenizer.hasMoreTokens()){
                    String tk=tokenizer.nextToken();
                    arrayList.add(tk);
                }
                line=reader.readLine();
            }
            int length=arrayList.size();
            stringArray=new String[length];
            for(int i=0; i<length; i++){
                stringArray[i]= (String)arrayList.get(i);
            }
        }catch(FileNotFoundException ex){
            ex.printStackTrace();
            System.out.println(ex.toString());
        }catch(IOException exc){
            exc.printStackTrace();
            System.out.println(exc.toString());
        }
        finally {

        }
        return stringArray;
    }
}