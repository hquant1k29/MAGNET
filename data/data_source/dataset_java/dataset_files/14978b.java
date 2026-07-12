public class GPTCloneBench  {

public static void countString(String str, char searchKey)  {
	
    Pattern pattern = Pattern.compile(String.valueOf(searchKey));
		
    Matcher matcher = pattern.matcher(str);
		
    int count = 0;
		
    while (matcher.find())  {
		
        count++;
			
    
		}
    System.out.println("\nNumber of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}