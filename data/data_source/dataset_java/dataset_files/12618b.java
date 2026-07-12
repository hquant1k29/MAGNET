public class GPTCloneBench  {

 public String getName (String value)  {
	
    int offset = -1;
		
    int number = value.length() > 3 ? Integer.parseInt(value.substring(value.length() - 3)) : Integer.parseInt(value);
		
    number %= 100;
		
    offset = (number < 10) ? (number - 1) : (number < 20) ? (number - 1) : offset;
		
    return offset >= 0 && offset < TOKENS.length ? TOKENS[offset] : "";
		

	}


}