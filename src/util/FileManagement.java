package util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class FileManagement {
    public static final String filePath = "C:\\Users\\Julian\\Documents\\UPTC\\Tercer semestre\\Programacion II\\Practica_archivos_planos\\archivos planos\\src\\persistence";
    public static final String fileExtension = ".txt";
    private PrintWriter pw;
    private File file;
    private FileReader fr;
    private BufferedReader br;
    public boolean createFile(String fileName){
        File file = new File(filePath+fileName+fileExtension);
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file,true),StandardCharsets.UTF_8))) {
         return true;   
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean writeFiles(String fileName, Object obj){
        File file = new File(filePath+fileName+fileExtension);
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file,true),StandardCharsets.UTF_8))) {
            pw.println(obj.toString());
            return true;   
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<String> readFile(String fiLeName){
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(filePath+fiLeName+fileExtension),StandardCharsets.UTF_8))){
            String line;
        while((line = br.readLine())!=null){
            lines.add(line);
        }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lines;
    }
    public boolean deleteline(String fileName, String textToDelete){
        File file = new File(filePath+fileName+ fileExtension);
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file),StandardCharsets.UTF_8))){
            String line;
            while ((line = br.readLine())!= null) {
                if (!line.contains(textToDelete)) {
                    lines.add(line);
                }
            }  
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file,false), StandardCharsets.UTF_8))) {
            for(String l : lines){
                pw.println(l);
            } 
            return true; 
        } 
            
        catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean updateLine(String fileName, String textToSearch, String newText){
        File file = new File(filePath+fileName+ fileExtension);
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file),StandardCharsets.UTF_8))){
            String line;
            while ((line = br.readLine())!= null) {
                if (line.contains(textToSearch)) {
                    lines.add(newText);
                }else{
                    lines.add(line);
                }
            }  
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file,false), StandardCharsets.UTF_8))) {
            for(String l : lines){
                pw.println(l);
            } 
            return true; 
        } 
            
        catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

}
