public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    System.out.print("Enter String");
		
    String s = new Scanner(System.in).nextLine();
		
    System.out.print("Enter Integer:");
		
    try  {
		
        int i = Integer.parseInt(new Scanner(System.in).nextLine());
			
    
		} catch (NumberFormatException nfe)  {
		
        System.err.println("Invalid Format!");
			
    
		}

	}


}