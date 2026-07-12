public class GPTCloneBench  {

public String getNick (String input)  {
	
    StringBuilder builder = new StringBuilder ();
		
    int index = -1;
		
    int num;
		
    if (input.length () > 3)  {
		
        num = Integer.parseInt (input.substring (input.length () - 3));
			
    
		} else  {
		
        num = Integer.parseInt (input);
			
    
		}
    num %= 100;
		
    index = num < 20 ? (num % 20) - 1 : (num < 10 ? (num % 10) - 1 : index);
		
    if (index != -1 && index < TOKENS.length)  {
		
        builder.append (TOKENS [index]);
			
    
		}
    return builder.toString ();
		

	}


}