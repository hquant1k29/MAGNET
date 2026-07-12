public class GPTCloneBench  {

public static void main(String... args)  {
	
    Processor processor = new Processor();
		
    new Random().longs(5, 0, 10000).forEach(i -> System.out.println(processor.getName(i)));
		
    new Random().doubles(4, 0, 10).mapToObj(d -> String.format("%.2f", d)).forEach(s -> System.out.println(processor.getName(s)));
		

	}


}