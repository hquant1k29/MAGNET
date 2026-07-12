public class GPTCloneBench  {

public String getName (String value)  {
	
    int offset = NO_VALUE;
		
    int number = value.length () > 3 ? Integer.valueOf (value.substring (value.length () - 3), 10): Integer.valueOf (value, 10);
		
    number %= 100;
		
    offset = (number < 20) ? ((number < 10) ? number - 1 : number - 1) : offset;
		
    return (offset != NO_VALUE && offset < TOKENS.length) ? TOKENS[offset] : "";
		

	}


}