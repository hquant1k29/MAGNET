public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int count = 0;
		
    String str = "hey, this is is string";
		
    Pattern pattern = Pattern.compile("\\bis\\b");
		
    Matcher matcher = pattern.matcher(str);
		
    while (matcher.find())  {
		
        count ++;
			
    
		}
    System.out.println(count);
		

	}


}