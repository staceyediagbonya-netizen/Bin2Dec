
import java.util.Scanner;

public class Bin2DecProject {
    
    public static String bin2Dec(String bin){
        if ( bin.isEmpty() || bin.length() > 8) return "this is not a 8 binary digit";
        
        int decimal = 0;
        
        for(int i = 0;i < bin.length();i++){
            char c = bin.charAt(i);
            if( c != '0' &&  c != '1'){
                return "Please type a correct binary number";
            }
            if(c == '1'){
                decimal += Math.pow(2, bin.length()- 1 - i);
            }
        }
        return Integer.toString(decimal);
    }

    public static void main(String[] args){
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Please type a binary number:");
            System.out.println("Result "+bin2Dec(scanner.nextLine().trim()));
        }
    }
}
