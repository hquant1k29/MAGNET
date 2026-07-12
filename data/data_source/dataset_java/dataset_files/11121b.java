public class GPTCloneBench  {

 
public String getName(String value)  {
	
    int number = Integer.valueOf(value.length() > 3 ? value.substring(value.length() - 3) : value);
		    return (number % 100 >= 20 ? TOKENS[number / 10 - 2] + (number % 10 != 0 ? UNION_SEPARATOR + unitProcessor.getName(number % 10) : "") : (number % 20 != 0 ? unitProcessor.getName(number % 20) : ""));
		

	}


}