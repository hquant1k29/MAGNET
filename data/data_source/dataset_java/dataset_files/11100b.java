public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "harikrishnan";
		
    LinkedList<Character> list = new LinkedList<>();
		
    for(char ch : s.toCharArray()) {
		
        if (!list.contains(ch)) {
			
            list.add(ch);
				
        
			}
    
		}
    System.out.println(list.toString());
		

	}


}