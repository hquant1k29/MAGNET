public class GPTCloneBench  {

public String getKeyWord (String str)  {
	
    StringBuilder strBuffer = new StringBuilder ();
		
    int index = NO_VALUE;
		
    int number = Integer.parseInt (str.length () > 3? str.substring(str.length () - 3) : str);
		
    number %= 100;
		
    if (number < 10)  {
		
        index = (number % 10) - 1;
			
    
		} else if (number < 20)  {
		
        index = (number % 20) - 1;
			
    
		}
    if (index != NO_VALUE && index < TOKENS.length)  {
		
        strBuffer.append (TOKENS[index]);
			
    
		}
    return strBuffer.toString ();
		

	}


}