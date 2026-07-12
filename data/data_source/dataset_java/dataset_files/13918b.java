public class GPTCloneBench  {

public void primeFactor()  {
	
    input = sc.nextInt();
		
    IntStream.rangeClosed(2, input).boxed().filter(this::isPrime).filter(this::divide).forEach(num ->  {
		
        factors.add(num);
			
        System.out.println("Adding a new int...");
			
    
		});
		
    factors.forEach(System.out::println);
		

	}


}