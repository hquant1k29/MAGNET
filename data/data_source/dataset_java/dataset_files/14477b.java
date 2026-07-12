public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "harikrishnan";
		
    StringBuilder s2 = new StringBuilder();
		
    for (char ch : s.toCharArray())  {
		
        if(s2.indexOf(String.valueOf(ch)) == -1) {
			
            s2.append(ch);
				
        
			}
    
		}
    System.out.println(s2);
		

	}


}