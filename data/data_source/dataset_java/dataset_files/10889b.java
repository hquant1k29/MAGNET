public class GPTCloneBench  {

 public String getName(String value)  {
	
    int number = value.length() > 3 ? Integer.parseInt(value.substring(value.length() - 3)) : Integer.parseInt(value);
		
    number %= 100;
		
    int offset = number < 10 ? number - 1 : number - 1;
		
    return offset >= 0 && offset < TOKENS.length ? TOKENS[offset] : "";
		

	}


}