package BasicPrograms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class Basic3 {
    public static void main(String[] args) 
        throws IOException{
            BufferedReader rock=new BufferedReader(new InputStreamReader(System.in));
            String name=rock.readLine();
            System.out.println(name);
    }
}
