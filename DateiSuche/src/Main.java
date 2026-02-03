import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        System.out.println("Enter the path: ");
        String path = userInput.nextLine();
        System.out.println("Enter the file name: ");
        String fileName = userInput.nextLine();
        search(fileName,path);
    }
    public static void search(String fileName, String path){
        File pathFile = new File(path);
        File[] pathList = pathFile.listFiles();
        if(pathList == null){
            System.out.println("Files not found");
            return;
        }for(File file : pathList){
            if(file.isDirectory()){
                System.out.println(file.getName());
            }else if(file.equals(fileName)){
                System.out.println(file.getName());
            }else{
                System.out.println("FILE NOT FOUND");
            }
        }
    }
}