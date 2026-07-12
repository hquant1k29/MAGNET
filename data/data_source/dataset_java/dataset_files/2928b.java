public class GPTCloneBench  {

  public static void main (String [] args) throws Exception  {
	
    final int fakeConstructorArg = 10;
		
    Short a = new Short ()  {
		
         {
			
            System.out.println ("arg = " + fakeConstructorArg);
				
        
			}
    
		}
    ;
		

	}


}