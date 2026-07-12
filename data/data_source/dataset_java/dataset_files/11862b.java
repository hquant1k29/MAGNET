public class GPTCloneBench  {

public static void main(String[] args)  {
	    System.out.println(args.length != 2 ? "usage: ./zipf size skew" : "");
		    ZipfGenerator zipf = new ZipfGenerator(Integer.parseInt(args[0]), Double.parseDouble(args[1]));
		    for (int i = 1;
		 i <= 10;
		 i++)  {
		
        System.out.println(String.format("%s %s", i, zipf.getProbability(i)));
			
    
		}    int[] hist = new int[12];
		
    System.out.println("Testing the probability distribution:");
		    for (int i = 1;
		 i <= 1000000;
		 i++)  {
		
        hist[zipf.next()]++;
			
    
		}    for (int i = 0;
		 i < 12;
		 i++)  {
		
        System.out.println(String.format("%s %s", i, (double) hist[i] / 1000000));
			
    
		}

	}


}