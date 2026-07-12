public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String string = "aaabbbbbaccc";
		
    char ch;
		
    int count = 0;
		
    String result = "";
		
    for ( int i = 0;
		 i <string.length();
		 i++)  {
		
        ch = string.charAt(i);
			
        for (int j = 0;
			 j < string.length();
			 j++)  {
			
            if (string.charAt(j) == ch) 
                count++;
				
        
			}
    string = string.replace(Character.toString(ch),"");
			
    result = result + ch + count;
			
    count = 0;
			
    
		}
    System.out.println ("result is = " + result);
		

	}


}