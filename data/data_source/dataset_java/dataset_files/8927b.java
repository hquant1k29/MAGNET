public class GPTCloneBench  {

public static void main(String [] args)  {
	
    int count = 0;
		
    String str = "hi there it is is line";
		
    Pattern regex = Pattern.compile("\\bis\\b");
		
    Matcher regexMatcher = regex.matcher(str);
		
    while (regexMatcher.find())  {
		
        count++;
			
    
		}
    System.out.println (count);
		

	}


}