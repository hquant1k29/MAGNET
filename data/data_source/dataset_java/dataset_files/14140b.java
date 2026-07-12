public class GPTCloneBench  {

 public static void main (String[] args) {
	
	String s = "harikrishna";
		
	char[] charArray = s.toCharArray();
		
	Set<Character> set = new HashSet<>();
		
	for (char c : charArray)  {
		
	    if (!(set.contains(c)))  {
			
		set.add(c);
				
	    
			}
	
		}
	StringBuilder sb = new StringBuilder();
		
	for (char c : set)  {
		
	   sb.append(c);
			
	
		}
	System.out.println(sb.toString());
		

	}


}