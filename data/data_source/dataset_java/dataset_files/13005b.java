public class GPTCloneBench  {

public String getName (String value)  {
	
    int number = parseLastThreeOrFullValue(value);
		
    int offset = getOffset(number);
		
    return offsetWithinTokens(offset) ? TOKENS[offset] : "";
		

	}


}