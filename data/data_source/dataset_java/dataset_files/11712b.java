public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String str = "AAABBBBCC";
		
    int i, length, count;
		
    char character;
		
    length = str.length();
		
    count = 1;
		    System.out.print("" + str.charAt(0));
		
    for (i = 1;
		 i < length;
		 i++)  {
		
        character = str.charAt(i);
			
        if (str.charAt(i) == str.charAt(i - 1))  {
			
            count++;
				
        
			} else  {
			
            System.out.print(count + "" + character);
				
            count = 1;
				
        
			}    
		}
    System.out.println(count);
		

	}


}