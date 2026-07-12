public class GPTCloneBench  {

 public static void countString (String str, char searchKey)  {
	
    int count = 0;
		
    for (int i = str.indexOf (searchKey);
		 i != -1;
		
        i = str.indexOf (searchKey, i + 1))  {
		 
        count++;
			 
    
		}
    System.out.println ("Number of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}