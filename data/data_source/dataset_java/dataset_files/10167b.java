public class GPTCloneBench  {

public static void countString(String str, char searchKey)  {
	
    int count = 0;
		
    int index = 0;
		
    while(index < str.length()) {
		
        if(str.charAt(index) == searchKey) count++;
			
        index++;
			
    
		}
    System.out.println ("Number of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}