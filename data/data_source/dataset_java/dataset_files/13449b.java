public class GPTCloneBench  {

public static void main(String... args)  {
	    if (args.length != 2)  {
		
        System.out.println("usage: ./zipf size skew");
			
        System.exit(-1);
			
    
		}    ZipfGenerator zipf = new ZipfGenerator(Integer.parseInt(args[0]), Double.parseDouble(args[1]));
		    Stream.iterate(1, i -> i <= 10, i -> i + 1)
            .map(i -> i + " " + zipf.getProbability(i))
            .forEachOrdered(System.out::println);
		    System.out.println("Testing the probability distribution:");
		
    int[] hist = new int[12];
		    for (int i = 0;
		 i < 1000000;
		 i++)  {
		
        hist[zipf.next()]++;
			
    
		}    Arrays.stream(hist)
            .forEach(i -> System.out.println(i + " " + i / 1000000.0));
		

	}


}