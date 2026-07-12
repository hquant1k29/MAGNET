public class GPTCloneBench  {

 public String getName (String value)  {
	
		StringBuilder buff = new StringBuilder ();
		
		int number;
		
		if ("".equals (value))  {
		
		    number = 0;
			
		
		} else if (value.length () > 4)  {
		
		    number = Integer.parseInt (value.substring (value.length ()-4),10);
			
		
		} else  {
		
		    number = Integer.parseInt (value);
			
		
		}
		number = Math.abs(number) % 1000;
		
		if (number >= 100)  {
		
		    buff.append (unitProcessor.getName (number / 100));
			
		    buff.append (SEPARATOR);
			
		    buff.append (SCALE.getName (EXPONENT));
			
		
		}
		String tensName = tensProcessor.getName (number % 100);
		
		if (! "".equals (tensName) && (number >= 100))  {
		
		    buff.append (SEPARATOR);
			
		
		}
		buff.append (tensName);
		
		return buff.toString ();
		

	}


}