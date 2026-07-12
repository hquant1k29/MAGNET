public class GPTCloneBench  {

 public String getName (String value)  {
	
    int offset = NO_VALUE;
		
    int number = value.length () > 3 ? Integer.parseInt(value.substring(value.length () - 3)) : Integer.parseInt(value);
		
    number %= 100;
		
    offset = number < 10 ? (number % 10) - 1 : number < 20 ? (number % 20) - 1 : offset;
		
    return offset != NO_VALUE && offset < TOKENS.length ? TOKENS[offset] : null;
		

	}


}