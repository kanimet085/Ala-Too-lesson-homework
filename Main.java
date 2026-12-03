import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // part 1

        // System.out.println("write your name:  ");
        // String name = sc.nextLine();

        // System.out.println(name.length());
        // System.out.println(name.charAt(0));
        // System.out.println(name.charAt(name.length() - 1));
        // System.out.println(name.toUpperCase());

        // part 2

        // name = name.trim();
        // if(name.length() >= 5 && !name.contains(" ")){
        //     System.out.println("correct name");
        // } else {
        //     System.out.println("invalid name");
        // }

        // part 3

        // System.out.println("write your email:  ");
        // String email = sc.nextLine();
        // if(email.toLowerCase().trim().endsWith("@university.edu")){
        //     System.out.println("correct email");
        // } else {
        //     System.out.println("invalid email");
        // }

        // part 4

        // System.out.println("write your name:  ");
        // String name = sc.nextLine();
        // System.out.println("write your last name:  ");
        // String lastName = sc.nextLine();

        // String together = "";

        // together += name + "." + lastName;
        // System.out.println(together);

        // part 5

        String words = sc.nextLine();


            f(words.contains("Java")){
            words.replace("Java", "Programming");
        }

        System.out.println(words);
        
    }
}