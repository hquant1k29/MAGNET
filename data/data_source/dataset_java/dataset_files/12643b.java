public class GPTCloneBench  {

public static void main(String... args)  {
	
    Processor processor = new DefaultProcessor();
		
    long[] values =  {
		0, 4, 10, 12
		};
    String[] strValues =  {
		"0", "4.00", "10.00"
		};
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        System.out.println(processor.getName(values[i]));
			
        System.out.println(processor.getName(strValues[i]));
			
    
		}

	}


}