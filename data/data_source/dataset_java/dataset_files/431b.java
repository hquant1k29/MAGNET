public class GPTCloneBench  {

//6. 
public static void main (String...a)  {
	 
    System.out.println("Please enter your string:");
		
    Scanner s =  new Scanner (System.in);
		 
    String str = s.nextLine ();
		 
  
    int [] array = new int[256];
		
  
    // Used to count the frequency of characters   
    for (int i = 0;
		
    i < str.length ();
		 i ++)  {
		 
        array[str.charAt(i)]++;
			 
    
		} 
  
    // Used to print the character and  
    // its frequency only once 
    for (int i = 0;
		
    i < 256;
		 i ++)  {
		 
        char character = (char)i;
			 
        if (array[i] > 0)  {
			 
            if (array[i] == 1)  {
				 
                System.out.print(character);
					 
            
				} 
            else  {
				 
                System.out.print(character + "" + array[i]);
					 
            
				} 
        
			} 
    
		}   

	} 


}