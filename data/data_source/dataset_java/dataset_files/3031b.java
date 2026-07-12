public class GPTCloneBench  {

  public static void main (String [] args) throws Exception  {
	
    final int fakeConstructorArg = 10;
		
    Byte a = new Byte ()  {
		
         {
			
            System.out.println ("arg = " + fakeConstructorArg);
				
        
			}
    
		}
    ;
		

	}


}