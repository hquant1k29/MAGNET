public class GPTCloneBench  {

public static final void main (String...aArgs)  {
	
    log ("Generating 10 random integers in range 1..10.");
		
    int START = 1;
		
    int END = 10;
		
    Random randomGenerator = new Random ();
		
    ArrayList<Integer> list = new ArrayList<>();
		
    for (int i = 0;
		 i < 10;
		 i++) {
		
        int randomInt = START + (int)(Math.random() * ((END - START) + 1));
			
        list.add(randomInt);
			
        log ("Generated : " + list.get(i) );
			
    
		}
    log ("Done");
			

	}


}