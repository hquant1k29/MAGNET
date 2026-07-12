public class GPTCloneBench  {

 public String getName(String value)  {
	
    int number = Integer.parseInt( value.length() > 3 ? value.substring( value.length() - 3 ) : value ) % 100;
		
    int offset = (number < 10) ? (number % 10 - 1) : (number % 20 - 1);
		
    return (offset != NO_VALUE && offset < TOKENS.length) ? TOKENS[offset] : "";
		

	}


}