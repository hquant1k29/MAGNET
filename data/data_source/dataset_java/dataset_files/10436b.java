public class GPTCloneBench  {

public static void main(String... args)  {
	
    Processor processor = new Processor();
		
    IntStream.range(0, 5).mapToLong(i -> i).forEach(i -> System.out.println(processor.getName(i)));
		
    IntStream.rangeClosed(0,5).mapToObj(i -> String.format("%.2f", i * 0.5)).forEach(s -> System.out.println(processor.getName(s)));
		

	}


}