package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;

public class Storage {
    public static void writeLine(String line){
        try{
            tryWriteLine(line);
        }catch(IOException e){
            System.err.println(e.getMessage());
        }
    }
    private static void tryWriteLine(String line) throws IOException{
        FileWriter fw = new FileWriter("results.txt",
        Charset.forName("utf-8"),
        true);
        fw.write(line);
        fw.close();
    }
}



