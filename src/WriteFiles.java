import java.io.*;
public class WriteFiles {
    public static void main(String[] args) {
        try(BufferedWriter reader = new BufferedWriter(new FileWriter("E:/newFileme.txt"))){
            reader.append("Hello How are you 2");
        }catch(Exception e){
            System.out.println(e);
        }
            
    }
}
