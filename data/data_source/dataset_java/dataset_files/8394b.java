public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    int valid = 6;
		
    Scanner scanner = new Scanner(System.in);
		
    System.out.println("Enter your username: ");
		
    String s = scanner.nextLine();
		    while (s.length() < valid)  {
		
        System.out.println("Enter a valid username must contain " + valid + " characters");
			
        System.out.println("Enter again: ");
			
        s = scanner.nextLine();
			
    
		}
    System.out.println("Username accepted: " + s);
		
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