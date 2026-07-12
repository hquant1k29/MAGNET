public class GPTCloneBench  {

 public String generateRandomPassword (final int length)  {
	
    if (length < 1)  {
		
        throw new IllegalArgumentException ("length must be greater than 0");
			
    
		}
    SecureRandom random = new SecureRandom();
		
    char[] buf = new char[length];
		
    for (int i = 0;
		 i <buf.length ;
		 i++)  {
		
        int index = random.nextInt(symbols.length);
			
        buf[i] = symbols[index];
			
    
		}
    return new String(buf);
		

	}


}