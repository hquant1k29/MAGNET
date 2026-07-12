public class GPTCloneBench  {

 public static void countString (String str, char value)  {
	
    int count = 0;
		
    for (char c : str.toCharArray())  {
		
        if (c == value)  {
			
            count++;
				
        
			}
    
		}
    System.out.println("Number of Occurrence of " + value + " is: " + count);
		

	}


}