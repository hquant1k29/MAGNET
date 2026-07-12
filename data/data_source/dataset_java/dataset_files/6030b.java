public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String str = "AAABBBBCC";
		
    int length = str.length ();
		
    int count = 1;
		
    String output = "";
		
    for (int i = 0;
		
    i < length;
		 i ++)  {
		
        if (i == length - 1)  {
			
            output += (str.charAt (i) + "" + count);
				
            break;
				
        
			}
        if (str.charAt (i) == str.charAt (i + 1))  {
			
            count ++;
				
        
			} else  {
			
            output += (str.charAt (i) + "" + count);
				
            count = 1;
				
        
			}
    
		}
    System.out.println (output);
		

	}


}