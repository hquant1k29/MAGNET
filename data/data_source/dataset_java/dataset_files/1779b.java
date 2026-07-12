public class GPTCloneBench  {

static void test_04 () throws FileNotFoundException  {
	
    final File file = new File ("data.txt");
		
    final Scanner scanner = new Scanner (file);
		
    int [] houseLocations = new int [73382];
		
    for (int counter = 0;
		
    counter < 73382;
		 counter ++)  {
		
        houseLocations [counter] = scanner.nextInt ();
			
    
		}
    scanner.close ();
		
    final int rounds = 500;
		
    final int [] uniqueHouseLocationsSorted = uniqueHouseLocationsSorted (houseLocations);
		
    final int transmitterRange = 73381;
		
    final long start = System.nanoTime ();
		
    for (int i = 0;
		
    i < rounds;
		 i ++)  {
		
        final int minNumOfTransmitters = minNumOfTransmitters (uniqueHouseLocationsSorted, transmitterRange);
			
    
		}
    final long end = System.nanoTime ();
		
    System.out.println ("Took: " + (end - start) + " nanoseconds..");
		

	}


}