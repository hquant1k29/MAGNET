public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "harikrishnan";
		
    HashSet<Character> set = new HashSet<>();
		
    String s2 = "";
		
    for(char ch : s.toCharArray()) {
		
        if(set.add(ch))
            s2 += ch;
			
    
		}
    System.out.println(s2);
		

	}


}