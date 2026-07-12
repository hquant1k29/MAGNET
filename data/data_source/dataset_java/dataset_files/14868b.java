public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "aaabbbbbaccc";
		
    StringBuilder result = new StringBuilder();
		
    while (!str.isEmpty())  {
		
        char ch = str.charAt(0);
			
        long count = str.chars().filter(c -> c == ch).count();
			
        result.append(ch).append(count);
			
        str = str.replace(String.valueOf(ch), "");
			
    
		}
    System.out.println(result);
		

	}


}