public class GPTCloneBench  {

 public String generateRandomPassword (final int length)  {
	
    if (length < 1)  {
		
        throw new IllegalArgumentException ("length must be greater than 0");
			
    
		}
    final SecureRandom secureRandom = new SecureRandom();
		
    final char[] buf = new char[length];
		
    for (int i = 0;
		 i < buf.length;
		 ++i)  {
		
        buf[i] = symbols[secureRandom.nextInt(symbols.length)];
			
    
		}
    return new String(buf);
		

	}


}