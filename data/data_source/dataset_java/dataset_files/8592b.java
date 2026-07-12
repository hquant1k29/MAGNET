public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "AAABBBCC";
		
    int count = 1;
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        if (i + 1 < str.length() && str.charAt(i) == str.charAt(i + 1))  {
			
            count++;
				
        
			} else  {
			
            sb.append(str.charAt(i) + "" + count);
				
            count = 1;
				
        
			}
    
		}
    System.out.println(sb.toString());
		

	}


}