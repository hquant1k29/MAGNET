public class GPTCloneBench  {

public static void countString (String str, char searchKey)  {
	
    int index = str.indexOf(searchKey);
		
    int count = 0;
		
    while (index >= 0)  {
		
        count++;
			
        index = str.indexOf(searchKey, index + 1);
			
    
		}
    System.out.println ("Number of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}