public class GPTCloneBench  {

public static void main(String... args)  {
	    if (args.length != 2)  {
		
        System.out.printf("usage: ./zipf size skew%n");
			
        System.exit(-1);
			
    
		}    ZipfGenerator zipf = new ZipfGenerator(Integer.decode(args[0]), Double.parseDouble(args[1]));
		    for (int i = 1;
		 i <= 10;
		 i++)  {
		
        System.out.printf("%d %f%n", i, zipf.getProbability(i));
			
    
		}    System.out.println("Testing the probability distribution:");
		
    int[] hist = new int[12];
		
    int sum = 0;
		    for (int i = 0;
		 i < 1000000;
		 i++)  {
		
        hist[zipf.next()]++;
			
    
		}    for (int i : hist)  {
		
        System.out.printf("%d %f%n", i, i / 1000000.0);
			
    
		}

	}


}