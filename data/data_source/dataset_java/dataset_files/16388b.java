public class GPTCloneBench  {

public static void main(String... args)  {
	    var expectedArgs = 2;
		
    if (args.length != expectedArgs)  {
		
        System.out.println("usage: ./zipf size skew");
			
        return;
			
    
		}    var size = Integer.parseInt(args[0]);
		
    var skew = Double.parseDouble(args[1]);
		
    var zipf = new ZipfGenerator(size, skew);
		    IntStream.rangeClosed(1, 10).mapToObj(i -> i + " " + zipf.getProbability(i))
            .forEach(System.out::println);
		    var hist = new int[12];
		
    System.out.println("Testing the probability distribution:");
		    IntStream.range(0, 1000000).forEach(i -> hist[zipf.next()]++);
		
    IntStream.range(0, 12).mapToObj(i -> i + " " + hist[i] / 1000000.0).forEach(System.out::println);
		

	}


}