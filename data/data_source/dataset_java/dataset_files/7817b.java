public class GPTCloneBench  {

 	public String getName (String value)  {
	
		boolean sign = false;
		
		if (value.startsWith ("-"))  {
		
			sign = true;
			
			value = value.substring (1);
			
		
		}
		int position = value.indexOf (".");
		
		String decimalNum = null;
		
		if (0 <= position)  {
		
			decimalNum = value.substring (position + 1);
			
			value = value.substring (0, position);
			
		
		}
		String name = processor.getName(value);
		
		if (name.equals(""))  {
		
			name = ZERO_TOKEN;
			
		
		} else if (sign)  {
			
			name = MINUS + SEPARATOR + name;
			
		
		}
		if (decimalNum != null && !decimalNum.equals(""))  {
		
			String zeroString = "";
			
			for (int i = 0;
			 i < decimalNum.length();
			 i++)  {
			
				zeroString += "0";
				
			
			}
			if (decimalNum.equals (zeroString))  {
			
				name = name + SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(- decimalNum.length());
				
			
			} else  {
			
				name = name + SEPARATOR + UNION_AND + SEPARATOR + processor.getName (decimalNum) + SEPARATOR + SCALE.getName(- decimalNum.length());
				
			
			}
		
		}
		return name;
		

	}


}