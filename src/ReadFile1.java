import java.io.*;
public class ReadFile1 {
    public static void main(String[] args) {
        try(BufferedReader reader = new BufferedReader(new FileReader("E:/newFileme.txt"))){
            String line;
            while((line = reader.readLine()) !=null){
                System.out.println(line);
            }
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
}
