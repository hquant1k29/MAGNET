public class GPTCloneBench  {

public static void main(String...args)  {
	
    Processor processor = new Processor();
		
    for (long i = 0;
		 i < 5;
		 i++)  {
		
        System.out.println(processor.getName(i));
			
    
		}
    for (double i = 0;
		 i < 3;
		 i++)  {
		
        String strVal = String.format("%.2f", i);
			
        System.out.println(processor.getName(strVal));
			
    
		}

	}


}