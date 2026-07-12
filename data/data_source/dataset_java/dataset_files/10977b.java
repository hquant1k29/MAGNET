public class GPTCloneBench  {

 public static void countString (String str, char searchKey)  {
	
    String count = "";
		
    int ctr = 0;
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        if (str.charAt (i) == searchKey)  {
			 
            count += str.charAt (i);
				 
            ctr += 1;
				
        
			}
    
		}
    System.out.println ("Number of Occurrence of " + searchKey + " is " + ctr + " in string " + str + "\nOccurrences: " + count);
		

	}


}