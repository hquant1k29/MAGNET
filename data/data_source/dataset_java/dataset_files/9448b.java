public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String str = "AAABBBBCC";
		
    int count = 1;
		
    StringBuilder builder = new StringBuilder();
		
    for (int i = 0;
		 i < str.length() - 1;
		 i++)  {
		
        if (str.charAt(i) == str.charAt(i + 1))  {
			
            count++;
				
        
			} else  {
			
            builder.append(str.charAt(i)).append(count);
				
            count = 1;
				
        
			}
    
		}
    builder.append(str.charAt(str.length() - 1)).append(count);
		
    System.out.println(builder.toString());
		

	}


}