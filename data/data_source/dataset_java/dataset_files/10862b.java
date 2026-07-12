public class GPTCloneBench  {

 public static void countString (String str, char searchKey)  {
	
    int ctr = 0;
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        if (str.charAt (i) == searchKey)  {
			 
            ctr ++;
				
        
			}
    
		}
    System.out.println("Number of Times '" + searchKey + "' appears in the string '" + str + "': " +  ctr);
		

	}


}