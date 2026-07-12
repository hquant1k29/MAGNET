public class GPTCloneBench  {

public static void main(String... args)  {
	    var size = Integer.parseInt(args[0]);
		
    var skew = Double.parseDouble(args[1]);
		
    var zipf = new ZipfGenerator(size, skew);
		    IntStream.rangeClosed(1, 10).mapToObj(i -> i + " " + zipf.getProbability(i))
            .forEachOrdered(System.out::println);
		    var histogram = new int[12];
		
    System.out.println("Testing the probability distribution:");
		    IntStream.range(0, 1000000).forEach(n -> histogram[zipf.next()]++);
		    IntStream.range(0, histogram.length)
        .mapToObj(i -> i + " " + (double) histogram[i] / 1000000)
        .forEach(System.out::println);
		
    
    if (args.length != 2)  {
		
        System.out.println("usage: ./zipf size skew");
			
        System.exit(-1);
			
    
		}

	}


}