public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    int valid = 6;
		
    Scanner scanner = new Scanner(System.in);
		
    System.out.println("Enter your username: ");
		
    String s = scanner.nextLine();
		
    while(s.length() < valid)  {
		
        System.out.println("Username must contain " + valid + " characters");
			
        System.out.println("Enter again: ");
			
        s = scanner.nextLine();
			
    
		}
    System.out.println("Username accepted: " + s);
		
    System.out.println("Enter your age: ");
		
    int a = scanner.nextInt();
		
    System.out.println("Age accepted: " + a);
		
    System.out.println("Enter your sex: ");
		
    String sex = scanner.nextLine();
		
    System.out.println("Sex accepted: " + sex);
		

	}


}