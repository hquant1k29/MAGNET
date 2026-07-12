public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String str = "aaabbbbbaccc";
		
    StringBuilder res = new StringBuilder();
		
    while (str.length() > 0)  {
		
        int count = (int) str.chars().filter(ch -> ch == str.charAt(0)).count();
			
        res.append(str.charAt(0)).append(count);
			
        str = str.replaceAll(Character.toString(str.charAt(0)), "");
			
    
		}
    System.out.println(res);
		

	}


}