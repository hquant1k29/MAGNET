public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    String output = "";
		
    while (s.length() > 0)  {
		
        int count = (int) s.chars().filter(ch -> ch == s.charAt(0)).count();
			
        output += s.charAt(0) + String.valueOf(count);
			
        s = s.replace(Character.toString(s.charAt(0)),"");
			
    
		}
    System.out.println(output);
		

	}


}