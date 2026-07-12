public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner sc = new Scanner(System.in);
		
    System.out.println("Enter String");
		
    String str = sc.next();
		
    System.out.println("Enter Integer:");
		
    try  {
		
        int num = Integer.valueOf(str);
			
    
		} catch (NumberFormatException e)  {
		
        System.err.println("Invalid Format!");
			
    
		}

	}


}