public class GPTCloneBench  {

 public static void main (String [ ] args)  {
	
    String s = "108";
		
    String t = "84";
		
    int calculation = 0;
		
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        for (int j = 0;
			 j < t.length();
			 j++)  {
			
            calculation += (s.charAt(i) - '0') * (t.charAt(j) - '0') * Math.pow(10, s.length() + t.length() - i - j - 2);
				
        
			}
    
		}
    System.out.println(calculation);
		

	}


}