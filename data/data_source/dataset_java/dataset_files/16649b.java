public class GPTCloneBench  {

public String getName (String value)  {
	
    String result = "";
		    int number = "".contains (value) ? 0 : value.length() > 4 ?
                 Integer.parseInt(value.substring (value.length () - 4)) :
                 Integer.parseInt(value);
		    if ((number %= 1000) >= 100) 
        result += (unitProcessor.getName (number / 100) + SEPARATOR + SCALE.getName (EXPONENT));
		    String tensName = tensProcessor.getName (number % 100);
		    if (! "".contains (tensName) && (number >= 100)) 
        result += (SEPARATOR + tensName);
		
    else
        result += tensName;
		    return result;
		

	}


}