public class GPTCloneBench  {

 public static final void main (String...aArgs)  {
	
   log ("Generating 15 random integers in range 30..40.");
		
    int START = 30;
		
    int END = 40;
		
    Random randomGenerator = new Random ();
		
    for (int idx = 1;
		
    idx <= 15;
		 ++ idx)  {
		
        showRandomInteger (START, END, randomGenerator);
			
    
		}
    log ("Done");
		

	}


}