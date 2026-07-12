public class GPTCloneBench  {

 
public String getName(String value)  {
	
    int number = Integer.parseInt(value.length() > 3 ? value.substring(value.length() - 3) : value) % 100;
		
    boolean tensFound = number >= 20;
		
    number = tensFound ? number % 10 : number % 20;
		
    return number == 0 ? "" : (tensFound ? TOKENS[number / 10 - 2] + UNION_SEPARATOR : "") + unitProcessor.getName(number);
		

	}


}