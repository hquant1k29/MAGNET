public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int offset = -1;
		
    int number = (value.length () > 3) ? Integer.parseInt(value.substring(value.length () - 3)) : Integer.parseInt(value);
		
    number %= 100;
		
    offset = number < 10 ? (number % 10) - 1 : number < 20 ? (number % 20) - 1 : offset;
		
    if (offset >= 0 && offset < TOKENS.length)  {
		
        buffer.append (TOKENS[offset]);
			
    
		}
    return buffer.toString ();
		

	}


}