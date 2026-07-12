public class GPTCloneBench  {

public String getName (String value)  {
	
    int number = parseLastThreeCharactersOrFullValue(value);
		
    number %= 100;
		
    int offset = getOffsetBasedOnNumberRange(number);
		
    return (isValidOffset(offset)) ? TOKENS[offset] : "";
		

	}


}