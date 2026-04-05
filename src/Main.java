// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {


        WindowPerUser window=new WindowPerUser(5,10);
        for (int i = 1; i <= 6; i++) {


            System.out.println(window.allowRequest("userId1"));
        }
    }
}