public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    Scanner input = new Scanner(System.in);
		
    final int acceptedLength = 6;
		
    Scanner one = new Scanner(System.in);
		
    System.out.println("Enter your username: ");
		
    String s = one.nextLine();
		
    if (s.length() < acceptedLength)  {
		
        System.out.println("Enter a valid username, the username must contain " + acceptedLength + " characters");
			
        System.out.println("Enter again: ");
			
        s = one.nextLine();
			
    
		}
    System.out.println("Username accepted: " + s);
		
    Scanner two = new Scanner(System.in);
		
    System.out.println("Enter your age: ");
		
    int a = two.nextInt();
		
    System.out.println("Age accepted: " + a);
		
    Scanner three = new Scanner(System.in);
		
    System.out.println("Enter your gender: ");
		
    String gender = three.nextLine();
		
    System.out.println("Gender accepted: " + gender);
		

	}


}