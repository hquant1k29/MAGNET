public class GPTCloneBench  {

public static void main (String...args)  {
	
    Processor processor = new Processor();
		
    long[] values =  {
		30, 400, 1000, 1200
		};
    String[] strValues =  {
		"3", "10.3", "00010.00"
		};
    Stream.of(values).forEach(val -> System.out.println(processor.getName(val)));
		
    Stream.of(strValues).forEach(strVal -> System.out.println(processor.getName(strVal)));
		

	}


}