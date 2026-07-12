public class GPTCloneBench  {

 public String getName(String value)  {
	
    int length = value.length();
		
    int number = Integer.parseInt(length > 3 ? value.substring(length - 3) : value) % 100;
		
    int offset = number < 10 ? number - 1 : number < 20 ? (number % 20) - 1 : NO_VALUE;
		
    return offset != NO_VALUE && offset < TOKENS.length ? TOKENS[offset] : "";
		

	}


}