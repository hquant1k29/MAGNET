public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String a = "108", b = "84";
		
    int sum = 0;
		
    for (int i = 0;
		 i < a.length();
		 i ++)  {
		
        for (int j = 0;
			 j < b.length();
			 j ++)  {
			
            sum += (a.charAt(i) - '0') * (b.charAt(j) - '0') * (int) Math.pow (10, a.length()+b.length()-i-j-2);
				
        
			}
    
		}
    System.out.println (sum);
		

	}


}