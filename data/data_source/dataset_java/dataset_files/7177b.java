public class GPTCloneBench  {

//2.
public static void main(String... a) 
 {
	 
    System.out.println("Enter the string:-");
		 
    Scanner sc = new Scanner(System.in);
		 
    String str = sc.nextLine();
		 
    int[] arr = new int[256];
		 
  
    // Counts the number of characters  
    // present in the given string 
    for (int i = 0;
		 i<str.length();
		 i++)  
     {
		 
        arr[str.charAt(i)]++;
			 
    
		} 
  
    // Print the characters and their  
    // corresponding frequencies 
    for (int i = 0;
		 i<256;
		 i++)  
     {
		 
        char ch = (char)i;
			 
        if(arr[i] > 0)  
         {
			 
            // Prints the character  
            // and its frequency  
            if(arr[i] == 1) 
            System.out.print(ch);
				 
            else
            System.out.print(ch + "" + arr[i]);
				 
        
			} 
    
		} 

	} 


}