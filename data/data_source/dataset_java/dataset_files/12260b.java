public class GPTCloneBench  {

public static void main (String...args)  {
	
    Processor processor = new Processor();
		
    List<Long> values = Arrays.asList(0L, 4L, 10L, 1200L);
		
    List<String> strValues = Arrays.asList("0", "1.3", "0001.00");
		
    values.forEach(val -> System.out.println(processor.getName(val)));
		
    strValues.forEach(strVal -> System.out.println(processor.getName(strVal)));
		

	}


}