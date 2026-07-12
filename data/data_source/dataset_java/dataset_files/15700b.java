public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String string = "aaabbbbbaccc";
		
    StringBuilder sb = new StringBuilder();
		
    while (string.length() > 0)  {
		
        char c = string.charAt(0);
			
        int count = (int) string.chars().filter(ch -> ch == c).count();
			
        sb.append(c).append(count);
			
        string = string.replaceAll(String.valueOf(c), "");
			
    
		}
    System.out.println(sb);
		

	}


}