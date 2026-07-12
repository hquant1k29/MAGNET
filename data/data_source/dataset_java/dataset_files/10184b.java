public class GPTCloneBench  {

 public static void main (String[] args)  {
	
    String s = "harikrishna";
		
    String s2 = "";
		
    HashMap<Character, Integer> map = new HashMap<>();
		
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        if (!(map.containsKey(s.charAt(i))))  {
			
            map.put(s.charAt(i), i);
				
            s2 = s2.concat(String.valueOf(s.charAt(i)));
				
        
			}
    
		}
    System.out.println(s2);
		

	}


}