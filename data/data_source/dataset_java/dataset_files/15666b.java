public class GPTCloneBench  {

 public static void countString (String str, char value)  {
	
    int count = 0;
		
    int index = 0;
		
    while (index >= 0 )  {
		
        int loc = str.indexOf(value, index);
			
        if (loc >= 0)  {
			
            count++;
				
            index = loc + 1;
				
        
			} else  {
			
            index = -1;
				
        
			}
    
		}
    System.out.println("Number of Occurrence of " + value + " is: " + count);
		

	}


}