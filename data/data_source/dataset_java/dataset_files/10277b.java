public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String s = "harikrishna";
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        String s_char = s.substring(i, i + 1);
			
        if (sb.indexOf(s_char) == -1)  {
			
            sb.append(s.charAt(i));
				
        
			}
    
		}
    System.out.println(sb.toString());
		

	}


}