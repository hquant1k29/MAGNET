public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String str = "AAABBBBCC";
		
    int length = str.length();
		    StringBuilder sb = new StringBuilder();
		
    int count = 1;
		
    int j = 0;
		
    for (int i = 1;
		 i < length;
		 i++)  {
		
        if (str.charAt(j) == str.charAt(i))  {
			
            count++;
				
        
			} else  {
			
            sb.append(str.charAt(j) + "" + count);
				
            j = i;
				
            count = 1;
				
        
			}
    
		}
    sb.append(str.charAt(j) + "" + count);
		
    System.out.println(sb.toString());
		

	}


}