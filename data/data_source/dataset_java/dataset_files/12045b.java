public class GPTCloneBench  {

public String getName(String value)  {
	
    int number = Integer.parseInt(value.substring(Math.max(0, value.length() - 3)));
		
    int units = number % 100;
		    return units >= 20 ? TOKENS[units / 10 - 2] + (units % 10 != 0 ? UNION_SEPARATOR + unitProcessor.getName(units % 10) : "") : unitProcessor.getName(units);
		

	}


}