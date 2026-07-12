public class GPTCloneBench  {

public String getName (String value)  {
	
    String result = "";
		
    int number = parseInt (lastThreeCharsOrDefault (value));
		
    number %= 100;
		
    int offset = -1;
		
    if(number < 20) offset = number - 1;
		
    if (isValid(offset)) result = TOKENS[offset];
		
    return result;
		

	}


}