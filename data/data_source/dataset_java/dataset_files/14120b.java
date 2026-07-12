public class GPTCloneBench  {

 public static void main (String[] args)  {
	 
	String s = "harikrishna";
		 
	String s2 = "";
		
	Map<Character, Integer> map = new LinkedHashMap<>();
		
	for (int i = 0;
		 i<s.length();
		 i++)  {
		
	   if (!(map.containsKey(s.charAt(i))))  {
			
	       map.put(s.charAt(i), i);
				
	       s2 = s2.concat(String.valueOf(s.charAt(i)));
				
	    
			}
	
		}
	System.out.println(s2);
		

	}


}