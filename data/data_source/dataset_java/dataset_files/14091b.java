public class GPTCloneBench  {

 public String generateRandomPassword ( final int length )  {
	
    if ( length < 1 )  {
		
        throw new IllegalArgumentException ( "length must be greater than 0" );
			
    
		}
    final char[] buf = new char[length];
		
    for ( int i = 0;
		 i < buf.length;
		 i++ )  {
		
        int j = RandomUtils.nextInt ( 0, symbols.length-1 );
			
        buf [i] = symbols [j];
			
    
		}
    return new String (buf);
		

	}


}