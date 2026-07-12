public class GPTCloneBench  {

public static void countString (String str, char searchKey)  {
	
    int count = 0;
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        if (str.charAt (i) == searchKey)  {
			
            System.out.println (str.charAt (i));
				
            count++;
				
        
			}
    
		}
    System.out.println ("Number of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}