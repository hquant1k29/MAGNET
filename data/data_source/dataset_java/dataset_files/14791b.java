public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    StringBuilder result = new StringBuilder();
		
    int n = s.length();
		
    for (int i = 0;
		 i < n;
		 i++)  {
		
        int count = 1;
			
        while ((i < n - 1) && (s.charAt(i) == s.charAt(i + 1)))  {
			
            i++;
				
            count++;
				
        
			}
        result.append(s.charAt(i)).append(count);
			
    
		}
    System.out.println(result);
		

	}


}