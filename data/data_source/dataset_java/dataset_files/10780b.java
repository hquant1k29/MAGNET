public class GPTCloneBench  {

 public static void countString (String str, char searchKey)  {
	
    int ctr = 0;
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        if (str.charAt (i) == searchKey)  {
			 
            ctr += 1;
				 
        
			}
    
		}
    System.out.println("Number of Occurrences of " + searchKey + " is " + ctr + " in string " + str);
		

	}


}