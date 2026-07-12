public class GPTCloneBench  {

public static void countString (String str, char value)  {
	
    int count = 0;
		
    for (char ch : str.toCharArray())  {
		
        if (ch == value)  {
			
            count++;
				
        
			}
    
		}
    System.out.println ("Number of Occurrence of " + value + " is:" + count);
		

	}


}