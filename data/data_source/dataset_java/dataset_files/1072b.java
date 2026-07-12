public class GPTCloneBench  {

 public static final void main (String...aArgs)  {
	
   log ("Generating 20 random integers in range 100..200.");
		
    int START = 100;
		
    int END = 200;
		
    Random randomGenerator = new Random ();
		
    for (int idx = 1;
		
    idx <= 20;
		 ++ idx)  {
		
        showRandomInteger (START, END, randomGenerator);
			
    
		}
    log ("Done");
		

	}


}