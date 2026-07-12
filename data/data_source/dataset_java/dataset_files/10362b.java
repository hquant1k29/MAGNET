public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean wasTens = false;
		
    int num = value.length() > 3 ? Integer.parseInt(value.substring(value.length() - 3)) : Integer.parseInt(value);
		
    num %= 100;
		
    StringBuilder sb = new StringBuilder(num >= 20 ? TOKENS[(num / 10) - 2] + (num %= 10) > 0 ? UNION_SEPARATOR + unitsProcessor.getName(num % 10) : "" : num % 20 != 0 ? unitsProcessor.getName(num % 20) : "");
		
    return sb.toString();
		

	}


}