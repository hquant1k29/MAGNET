public class GPTCloneBench  {

 public String generateRandomPassword ( final int length )  {
	
    if ( length < 1 )  {
		
        throw new IllegalArgumentException ( "length must be greater than 0" );
			
    
		}
    final char[] buf = new char[length];
		
    for ( int i = 0;
		 i < length;
		 i++ )  {
		
        Random rand = new Random ();
			 
        buf [ i ] = symbols [ rand.nextInt ( symbols.length ) ];
			
    
		}
    return new String(buf);
		

	}


}