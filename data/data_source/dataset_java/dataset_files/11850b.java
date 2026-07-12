public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		 String r = "";
		
    while(s.length() > 0)  {
		
        int count = (int) s.chars().filter(ch -> ch == s.charAt(0)).count();
			
        r += s.charAt(0) + Integer.toString(count);
			
        s = s.replaceAll(Character.toString(s.charAt(0)), "");
			
    
		}
    System.out.println(r);
		

	}


}