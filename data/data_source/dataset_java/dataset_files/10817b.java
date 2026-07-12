public class GPTCloneBench  {

public static void main(String... args)  {
	    if (!(args.length == 2))  {
		
        System.out.println("usage: ./zipf size skew");
			
        return;
			
    
		}    var zipf = new ZipfGenerator(Integer.decode(args[0]), Double.parseDouble(args[1]));
		    Stream.iterate(1, i -> i <= 10, i -> i + 1)
            .map(i -> i + " " + zipf.getProbability(i))
            .forEach(System.out::println);
		
    var histogram = new int[12];
		
    System.out.println("Testing the probability distribution:");
		    IntStream.range(0, 1000000).forEach(i -> histogram[zipf.next()]++);
		
    
    Stream.of(histogram)
        .forEach(i -> System.out.println(i + " " + i / 1000000.0));
		

	}


}