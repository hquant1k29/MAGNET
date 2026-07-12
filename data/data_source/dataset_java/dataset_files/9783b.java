public class GPTCloneBench  {

public static void countString (String str, char value)  {
	
    String [] arr = str.split ("");
		
    int occurance = 0;
		
    for (String s : arr)  {
		
        for (char ch : s.toCharArray ())  {
			
            if (ch == value)  {
				
                occurance++;
					
            
				}   
            System.out.println ("Number of Occurrence of " + ch + " is:" + occurance);
				
        
			}
    
		}

	}


}