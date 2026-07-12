public class GPTCloneBench  {

//9. 
public static void main(String... a) 
 {
	 
    System.out.println("Please type the string: ");
		
    Scanner sc = new Scanner(System.in);
		 
    String str = sc.nextLine();
		 
    int[] arr = new int[256];
		 
  
    // Counts the number of characters  
    // present in the given string 
    for (int i = 0;
		 i < str.length();
		 i++) 
        arr[str.charAt(i)]++;
		 
  
    // Print the characters and their  
    // corresponding frequencies 
    for (int i = 0;
		 i < 256;
		 i++) 
     {
		 
        char character = (char)i;
			 
        if (arr[i] > 0)  
         {
			 
            // Prints the character  
            // and its frequency. The 
            // If the frequency is 1, it
            // prints only the character  
            if(arr[i] == 1) 
            System.out.print(character);
				 
            else
            System.out.print(character + "" + arr[i]);
				 
        
			} 
    
		} 

	} 


}