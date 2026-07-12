public class GPTCloneBench  {

 public static void main (String[] args)  {
	 
	String s = "harikrishna";
		 
	String s2 = "";
		
	Character[] chars = new Character[s.length()];
		
	int count = 0;
		
	for (int i = 0;
		 i<s.length();
		 i++)  {
		
	   if (!(Arrays.asList(chars).contains(s.charAt(i))))  {
			
	       chars[count] = s.charAt(i);
				
	       count++;
				
	       s2 = s2.concat(String.valueOf(s.charAt(i)));
				
	    
			}
	
		}
	System.out.println(s2);
		

	}


}