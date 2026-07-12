public class GPTCloneBench  {

 
public String getName(String value)  {
	
      StringBuilder buffer = new StringBuilder();
		
      int number = value.length() > 3 ? Integer.valueOf(value.substring(value.length() - 3)) : Integer.valueOf(value);
		
      boolean tensFound = number % 100 >= 20;
		
      number = number % 100;
		
      if (tensFound)  {
		
          buffer.append(TOKENS[(number / 10) - 2]);
			
          number %= 10;
			
      
		} else  {
		
          number %= 20;
			
      
		}
      if (number != 0)  {
		
          buffer.append(tensFound ? UNION_SEPARATOR : "").append(unitProcessor.getName(number));
			
      
		}
      return buffer.toString();
		

	}


}