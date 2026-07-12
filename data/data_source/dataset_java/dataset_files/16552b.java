public class GPTCloneBench  {

public static void main (String...args)  {
	
    Processor processor = new Processor();
		
    long[] values =  {
		0, 4, 10, 1200
		};
    String[] strValues =  {
		"0", "1.3", "0001.00"
		};
    Arrays.stream(values).forEach(val -> System.out.println(processor.getName(val)));
		
    Arrays.stream(strValues).forEach(strVal -> System.out.println(processor.getName(strVal)));
		

	}


}