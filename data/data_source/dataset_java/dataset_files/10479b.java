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
				
            System.out.println("Enter again: ");
				
        
			}
    
		}
    System.out.println("Enter your age: ");
		
    int a = scanner.nextInt();
		
    System.out.println("Age accepted: " + a);
		
    String sex;
		
    do  {
		
        System.out.println("Enter your sex: ");
			
        sex = scanner.nextLine();
			
    
		} while (sex.isEmpty());
		
    System.out.println("Sex accepted: " + sex);
		

	}


}