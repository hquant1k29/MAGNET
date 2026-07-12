public class GPTCloneBench  {

 	public String getName (String value)  {
	
		boolean isNegative = false;
		
		if (value.startsWith("-"))  {
		
			isNegative = true;
			
			value = value.substring(1);
			
		
		}
		
		int decimalPosition = value.indexOf(".");
		
		String decimalValue = null;
		
		if (0 <= decimalPosition)  {
		
			decimalValue = value.substring (decimalPosition + 1);
			
			value = value.substring (0, decimalPosition);
			
		
		}
		String name = processor.getName(value);
		
		if (name.equals(""))  {
		
			name = ZERO_TOKEN;
			
		
		} else if (isNegative)  {
		
			name = MINUS + SEPARATOR + name;
			
		
		}
		if (decimalValue != null && !decimalValue.equals(""))  {
		
			String allzerocomprisedDecimalValue = "";
			
			for (int i = 0;
			 i < decimalValue.length();
			 i++)  {
			
				allzerocomprisedDecimalValue += "0";
				
			
			}
			if (decimalValue.equals(allzerocomprisedDecimalValue))  {
			
				name += SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(- decimalValue.length());
				
			
			} else  {
			
				name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(- decimalValue.length());
				
			
			}
		
		}
		return name;
		

	}


}