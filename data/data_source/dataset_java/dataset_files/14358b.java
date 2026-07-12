public class GPTCloneBench  {

public void primeFactor()  {
	
    input = sc.nextInt();
		
    IntStream.rangeClosed(2, input).filter(num -> isPrime(num) && divide(num)).forEach(num ->  {
		
        factors.add(num);
			
        System.out.println("Adding a new int...");
			
    
		});
		
    printElements(factors);
		

	}


}