public class GPTCloneBench  {

public void printSquare(int min, int max)  {
	
    for (int i = min;
		 i <= max;
		 i++)  {
		
        Stream.concat(Stream.iterate(i, n -> n + 1).limit(max - i + 1),
                Stream.iterate(min, m -> m + 1).limit(i - min)).forEach(System.out::print);
			
        System.out.println();
			
    
		}

	}


}