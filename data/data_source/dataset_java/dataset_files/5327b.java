public class GPTCloneBench  {

  public static void main (String [] args) throws Exception  {
	
    final int fakeConstructorArg = 10;
		
    Float a = new Float ()  {
		
         {
			
            System.out.println ("arg = " + fakeConstructorArg);
				
        
			}
    
		}
    ;
		

	}


}