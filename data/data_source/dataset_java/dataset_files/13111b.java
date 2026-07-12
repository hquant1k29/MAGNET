public class GPTCloneBench  {

public String getName (String value)  {
	
    int number = parseLastThreeCharsOrFullValue(value);
		
    number %= 100;
		
    int offset = calculateOffset(number);
		
    return (offset != NO_VALUE && offset < TOKENS.length) ? TOKENS[offset] : "";
		

	}


}