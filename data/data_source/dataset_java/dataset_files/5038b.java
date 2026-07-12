public class GPTCloneBench  {

 public static final void main (String...aArgs)  {
	
   log ("Generating 5 random integers in range 50..60.");
		
    int START = 50;
		
    int END = 60;
		
    Random randomGenerator = new Random ();
		
    for (int idx = 1;
		
    idx <= 5;
		 ++ idx)  {
		
        showRandomInteger (START, END, randomGenerator);
			
    
		}
    log ("Done");
		

	}


}