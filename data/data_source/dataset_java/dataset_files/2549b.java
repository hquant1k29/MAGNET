public class GPTCloneBench  {

  public static void main (String [] args) throws Exception  {
	
    final int fakeConstructorArg = 10;
		
    String a = new String ()  {
		
         {
			
            System.out.println ("arg = " + fakeConstructorArg);
				
        
			}
    
		}
    ;
		

	}


}