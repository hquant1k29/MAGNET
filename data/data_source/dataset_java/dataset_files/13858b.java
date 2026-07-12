public class GPTCloneBench  {

 public String getName (String value)  {
	
    int offset = NO_VALUE;
		
    int number = Integer.parseInt(value.length () > 3 ? value.substring (value.length () - 3) : value);
		
    number %= 100;
		
    offset = number < 10 ? (number - 1) : number < 20 ? ((number % 20) - 1) : offset;
		
    return (offset != NO_VALUE && offset < TOKENS.length) ? TOKENS[offset] : "";
		

	}


}