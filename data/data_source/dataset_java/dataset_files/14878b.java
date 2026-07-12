public class GPTCloneBench  {

public static void countString(String str, char searchKey)  {
	
    int count = 0;
		
    for(char c: str.toCharArray()) {
		
        if(c == searchKey) count++;
			
    
		}
    System.out.format("\nNumber of Occurrence of %c is %d in string %s\n", searchKey, count, str);
		

	}


}