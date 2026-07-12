public class GPTCloneBench  {

// 4.
public static void main(String... a) 
 {
	 
    System.out.println("Enter your string: ");
		
    Scanner scan = new Scanner(System.in);
		
    String str = scan.nextLine();
		
    int[] arr = new int[256];
		
  
    // Counts the number of characters 
    // present in the given string 
    for (int i = 0;
		 i < str.length();
		 i++) 
     {
		 
        arr[str.charAt(i)]++;
			 
    
		} 
  
    // Print the characters and their 
    // corresponding frequencies 
    for (int i = 0;
		 i < 256;
		 i++) 
     {
		 
        char character = (char)i;
			 
        if (arr[i] > 0) 
         {
			 
            if (arr[i] == 1) 
            System.out.print(character);
				 
            else
            System.out.print(character + "" + arr[i]);
				 
        
			} 
    
		} 

	}


}