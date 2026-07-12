public class GPTCloneBench  {

public String getName (String value)  {
	
    int number = getNumber(value);
		
    int offset = getOffset(number);
		
    return isValidOffset(offset) ? TOKENS[offset] : "";
		

	}


}