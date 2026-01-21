import java.io.*;
public class NewClass {
    //creating a new text file
    public static void main(String[] args) {
        //Absolute path
        File obj = new File("E:/newFileme2.txt");
        try{
            if(obj.createNewFile()){
                System.out.println("New File Created");
                
            }else{
                System.out.println("File already exists");
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
}
