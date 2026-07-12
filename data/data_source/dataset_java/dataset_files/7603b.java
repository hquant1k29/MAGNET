public class GPTCloneBench  {

public static void main(String[] args)  {
	    if (args.length != 2)  {
		
        System.out.println("usage: ./zipf size skew");
			
        System.exit(-1);
			
    
		}    ZipfGenerator zipf = new ZipfGenerator(Integer.parseInt(args[0]), Double.parseDouble(args[1]));
		    int[] hist = new int[12];
		
    double probability;
		    for (int i = 1;
		 i <= 10;
		 i++)  {
		
        probability = zipf.getProbability(i);
			
        System.out.println(i + " " + probability);
			
    
		}    System.out.println("Testing the probability distribution:");
		    for (int i = 1;
		 i <= 1000000;
		 i++)  {
		
        hist[zipf.next()]++;
			
    
		}    for (int i = 0;
		 i < 12;
		 i++)  {
		
        System.out.println(i + " " + (double) hist[i] / 1000000);
			
    
		}

	}


}