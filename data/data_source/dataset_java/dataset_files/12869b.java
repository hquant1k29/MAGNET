public class GPTCloneBench  {

public static void main (String...args)  {
	
    Processor processor = new Processor();
		
    long[] values =  {
		0, 4, 10, 12, 100
		};
    String[] strValues =  {
		"0", "1.3", "0001.00"
		};
    for (long val : values)  {
		
        System.out.println(processor.getName(val));
			
    
		}
    for (String strVal : strValues)  {
		
        System.out.println(processor.getName(strVal));
			
    
		}

	}


}