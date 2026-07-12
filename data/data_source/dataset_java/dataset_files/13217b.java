public class GPTCloneBench  {

 private static void decimalToHex (int decimal)  {
	
	  StringBuilder hex = new StringBuilder();
		
	  
	  for (int i = 32;
		 i > 0;
		 i -= 4) {
		
	    int hexdigit = (decimal >> i) & 0xF;
			
	    if (hexdigit == 0 && hex.length() == 0)
	      continue;
			  
	    if (hexdigit >= 0 && hexdigit <= 9)
	      hex.append((char)(hexdigit + '0'));
			
	    else
	      hex.append((char)(hexdigit - 10 + 'A'));
			  
	  
		}
	  System.out.println(hex.toString());
		
	  decimal /= 16;
		

	}


}