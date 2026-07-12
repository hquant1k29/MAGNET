public class GPTCloneBench  {

  public static void main (String [] args) throws Exception  {
	
    final int fakeConstructorArg = 10;
		
    Boolean a = new Boolean ()  {
		
         {
			
            System.out.println ("arg = " + fakeConstructorArg);
				
        
			}
    
		}
    ;
		

	}


}