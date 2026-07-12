public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Processor processor = new DynamicProcessor();
		
    loopLongValues(processor);
		
    loopStringValues(processor);
		
    generateBigNumber(processor);
		

	}


}