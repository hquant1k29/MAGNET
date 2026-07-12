public class GPTCloneBench  {

public void printSquare(int min, int max)  {
	
    for (int i = min;
		 i <= max;
		 i++)  {
		
        System.out.println(IntStream.range(i, max + 1).mapToObj(Integer::toString).collect(Collectors.joining()) +
                IntStream.range(min, i).mapToObj(Integer::toString).collect(Collectors.joining()));
			
    
		}

	}


}