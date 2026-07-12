public class GPTCloneBench  {

public String getName (String value)  {
	
    int number = parseThreeLastDigitsOrCompleteNumber(value);
		
    int offset = getNumberFromOneToTwentyOrNoValue(number);
		
    return offsetIsInRangeOfTokens(offset) ? TOKENS[offset] : "";
		

	}


}