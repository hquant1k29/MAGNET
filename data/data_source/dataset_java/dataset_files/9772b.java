public class GPTCloneBench  {

public static void countString (String str, char value)  {
	
    String [] arr = str.split ("");
		
    StringBuffer tempString = new StringBuffer ();
		
    int occurance = 0;
		
    for (String s : arr)  {
		
        tempString.append (s);
			
        for (char ch : s.toCharArray ())  {
			
            if (ch == value)  {
				
                occurance++;
					
            
				}  
            System.out.println ("Number of Occurrence of " + ch + " is:" + occurance);
				
        
			}
    
		}

	}


}