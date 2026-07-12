public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "harikrishnan";
		
    Set<Character> set = new LinkedHashSet<>();
		
    for(char ch : s.toCharArray()) {
		
        set.add(ch);
			
    
		}
    System.out.println(set.toString());
		

	}


}