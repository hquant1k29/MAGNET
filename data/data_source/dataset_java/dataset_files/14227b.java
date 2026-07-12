public class GPTCloneBench  {

 
public String getName(String value)  {
	
    int number = Integer.parseInt(value);
		
    number = number % 100;
		    String end = number >= 20 ? TOKENS[number / 10 - 2] + (number % 10 != 0 ? UNION_SEPARATOR + unitProcessor.getName(number % 10) : "") : unitProcessor.getName(number);
		    return end;
		

	}


}