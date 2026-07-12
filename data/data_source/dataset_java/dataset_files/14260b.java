public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "harikrishnan";
		
    StringBuilder result = new StringBuilder(s.length());
		
    for (char ch : s.toCharArray())  {
		
        if(result.indexOf(String.valueOf(ch)) == -1) {
			
            result.append(ch);
				
        
			}
    
		}
    System.out.println(result);
		

	}


}