public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String s = "harikrishna";
		
    String s2 = "";
		
    List<Character> list = new ArrayList<>();
		
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        if (!(list.contains(s.charAt(i))))  {
			
            list.add(s.charAt(i));
				
            s2 = s2.concat(String.valueOf(s.charAt(i)));
				
        
			}
    
		}
    System.out.println(s2);
		

	}


}