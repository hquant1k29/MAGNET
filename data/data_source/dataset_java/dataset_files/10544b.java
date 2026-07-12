public class GPTCloneBench  {

public void printSquare(int min, int max)  {
	
    IntStream.rangeClosed(min, max).forEach(i ->  {
		
        IntStream.iterate(i, n -> n + 1).limit(max - i + 1).forEach(System.out::print);
			
        IntStream.range(min, i).forEach(System.out::print);
			
        System.out.println();
			
    
		});
		

	}


}