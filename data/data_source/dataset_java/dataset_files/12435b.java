public class GPTCloneBench  {

public static void main (String...args)  {
	
    Processor processor = new Processor();
		
    Stream.of(0L, 4L, 10L, 12L, 100L, 108L).forEach(val -> System.out.println(processor.getName(val)));
		
    Stream.of("0", "1.30", "0001.00", "3.141592").forEach(strVal -> System.out.println(processor.getName(strVal)));
		

	}


}