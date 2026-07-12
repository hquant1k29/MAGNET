public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "harikrishnan";
		
    String s2 = "";
		
    for(char ch : s.toCharArray()) {
		
        if(!s2.contains(String.valueOf(ch)))
            s2 += ch;
			
    
		}
    System.out.println(s2);
		

	}


}