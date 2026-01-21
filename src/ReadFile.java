import java.io.*;
public class ReadFile {
    public static void main(String[] args) {
        byte[] array = new byte[1000];
        
        try{
            InputStream input = new FileInputStream("E:/newFileme.txt");
            System.out.println(input.available());
            
            input.read(array);
            String data = new String(array);
            System.out.println(data);
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
