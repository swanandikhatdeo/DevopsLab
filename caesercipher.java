import java.util.*;
public class caesercipher{

    public static String cipher(String str, int shift)
    {
        String ans = "";
        for(int i = 0; i< str.length(); i++)
        {
            char ch = str.charAt(i);
            if(ch >= 'A' && ch <= 'Z')
            {
                ch = (char) ('A' + (ch - 'A' + shift) % 26);
            }
            else if(ch >= 'a' && ch <= 'z')
            {
                ch = (char) ('a' + (ch - 'a' + shift) % 26);
            }
            ans += ch;
        }
        return ans;
    }

    public static String decipher(String str, int shift)
    {
        String res = "";
        for(int i = 0; i< str.length(); i++)
        {
            char ch = str.charAt(i);
            if(ch >= 'A' && ch <= 'Z')
            {
                ch = (char) ('A' + (ch - 'A' - shift + 26) % 26);
            }
            else if(ch >= 'a' && ch <= 'z')
            {
                ch = (char) ('a' + (ch - 'a' - shift + 26) % 26);
            }
            res += ch;
        }
        return res;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt");

        System.out.println("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter a string");
        String str = sc.nextLine();

        System.out.println("Enter shift value");
        int shift = sc.nextInt();

        if(choice == 1)
        {
            String encrypted = cipher(str, shift);
            System.out.println("Cipher text : " +encrypted);
        }
        else if(choice == 2)
        {
            String dencrypted = decipher(str, shift);
            System.out.println("Decipher text : " +dencrypted);
        }
        else
        {
            System.out.println("INvalid choice");
        }
    }
}