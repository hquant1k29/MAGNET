public class GPTCloneBench  {

 public String generateRandomPassword (final int length)  {
	
    if (length < 1)  {
		
        throw new IllegalArgumentException ("length must be greater than 0");
			
    
		}
    char [] buf = new char [length];
		
    for (int i= 0;
		 i<buf.length;
		 i++)  {
		
        buf[i] = symbols[ThreadLocalRandom.current().nextInt(symbols.length)];
			
    
		}
    return new String (buf);
		

	}


}