public class GPTCloneBench  {

 	public String getName (String value)  {
	
		boolean negative = false;
		
		if (value.startsWith ("-"))  {
		
			negative = true;
			
			value = value.substring (1);
			
		
		}
		int iPos = value.indexOf (".");
		
		String decVal = null;
		
		if (0 <= iPos)  {
		
			decVal = value.substring (iPos + 1);
			
			value = value.substring (0, iPos);
			
		
		}
		String name = processor.getName (value);
		
		if (name.isEmpty())  {
		
			name = ZERO_TOKEN;
			
		
		} else if (negative)  {
		
			name = MINUS + SEPARATOR + name;
			
		
		}
		if (decVal != null && !decVal.isEmpty())  {
		
			String zerodecVal = "";
			
			for (int i = 0;
			 i < decVal.length ();
			 i++)  {
			
				zerodecVal += "0";
				
			
			}
			if (decVal.equals (zerodecVal))  {
			
				name += SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName (- decVal.length ());
				
			
			} else  {
			
				name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName (decVal) + SEPARATOR + SCALE.getName (- decVal.length ());
				
			
			}
		
		}
		return name;
		

	}


}