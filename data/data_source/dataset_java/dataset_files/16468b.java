public class GPTCloneBench  {

 private static void decimalToHex (int decimal)  {
	
	  StringBuilder output = new StringBuilder();
		
	  while (decimal > 0)
	   {
		
	    int hexdigit = (decimal & 0xF);
			
	    if (hexdigit < 10) 	
	      output.append((char)('0' + hexdigit));
			
	    else
	      output.append((char)('A' + (hexdigit - 10)));
			
	    decimal = decimal >> 4;
			
	  
		}
	  int lenDiff = Math.max(0,8-output.length());
		
	  for (int i=0;
		i<lenDiff;
		i++)
	    output.append('0');
		
	  System.out.print(output.reverse());
		
	  decimal /= 16;
			

	}


}