public class GPTCloneBench  {

public static void main(String... args)  {
	
    Processor processor = new Processor();
		
    Stream.iterate(0L, i -> i+2).limit(5).forEach(i -> System.out.println(processor.getName(i)));
		
    Stream.iterate(0d, i -> i+0.5).limit(4).map(i -> String.format("%.2f", i)).forEach(s -> System.out.println(processor.getName(s)));
		

	}


}