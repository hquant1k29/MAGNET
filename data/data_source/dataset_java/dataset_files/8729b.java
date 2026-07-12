public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    Scanner scanner = new Scanner(System.in);
		
    int valid = 6;
		
    boolean accepted = false;
		
    while (!accepted)  {
		
        System.out.println("Enter your username: ");
			
        String s = scanner.nextLine();
			
        if (s.length() >= valid)  {
			
            accepted = true;
				
            System.out.println("Username accepted: " + s);
				
        
			} else  {
			
            System.out.println("Username must contain " + valid + " characters");
				
        
			}
    
		}
    System.out.println("Enter your age: ");
		
    int a = scanner.nextInt();
		
    System.out.println("Age accepted: " + a);
		
    System.out.println("Enter your sex: ");
		
    String sex = scanner.nextLine();
		
    System.out.println("Sex accepted: " + sex);
		

	}


}