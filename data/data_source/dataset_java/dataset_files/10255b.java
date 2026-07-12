public class GPTCloneBench  {

public static void main (String...args)  {
	
    Processor processor = new SimpleProcessor ();
		
    loopLongValues(processor);
		
    loopStringValues(processor);
		
    generateBigNumber(processor);
		

	}


}