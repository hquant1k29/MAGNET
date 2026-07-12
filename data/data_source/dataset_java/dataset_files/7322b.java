public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    final int valid = 6;
		
    System.out.println("Enter your username: ");
		    Scanner input = new Scanner(System.in);
		
    String s = input.nextLine();
		    do  {
		
        System.out.println("Enter a valid username must contain " + valid + " characters");
			
        System.out.println("Enter again: ");
			
        s = input.nextLine();
			
    
		} while (s.length() < valid);
		
    System.out.println("Username accepted: " + s);
		
    System.out.println("Enter your age: ");
		
    int a = input.nextInt();
		
    System.out.println("Age accepted: " + a);
		
    System.out.println("Enter your sex: ");
		
    String sex = input.nextLine();
		
    System.out.println("Sex accepted: " + sex);
		

	}


}