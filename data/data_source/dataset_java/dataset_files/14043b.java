public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number = value.trim().isEmpty() ? 0 : Integer.valueOf(value.trim().length() > 4 ? value.trim().substring(value.length() - 4) : value.trim(), 10);
		
    number %= 1000;
		
    String tensName = tensProcessor.getName(number % 100);
		
    return buffer.append((number >= 100) ? unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT) + (tensName.isEmpty() ? "" : SEPARATOR) : "").append(tensName).toString();
		

	}


}