import java.io.*;
public class WriteFiles1 {
        public static void main(String[] args) {
        try(BufferedWriter reader = new BufferedWriter(new FileWriter("E:/newFileme.txt",true))){
           
            reader.append("Hello How are you 3");
        }catch(Exception e){
            System.out.println(e);
        }
            
        }
}
