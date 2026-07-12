public class GPTCloneBench  {

 public static void main (String [] args) throws Exception  {
	
    final int fakeConstructorArg = 10;
		
    Object a = new Object ()  {
		
         {
			
            String message = String.format("arg = %d", fakeConstructorArg);
				
            Logger.getLogger("TestLogger").info(message);
				
        
			}
    
		};

	}


}