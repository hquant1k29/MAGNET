public class GPTCloneBench  {

public String getSignature (String input)  {
	
    StringBuilder stringBuilder = new StringBuilder ();
		
    int index = NO_VALUE;
		
    int parsedNumber = Integer.parseInt (input.length() > 3? input.substring(input.length() - 3) : input);
		
    parsedNumber %= 100;
		
    index = parsedNumber < 10? (parsedNumber % 10) - 1: (parsedNumber < 20? (parsedNumber % 20) - 1: index);
		
    if (index != NO_VALUE && index < TOKENS.length)  {
		
        stringBuilder.append (TOKENS[index]);
			
    
		}
    return stringBuilder.toString ();
		

	}


}