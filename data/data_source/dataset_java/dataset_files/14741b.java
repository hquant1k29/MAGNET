public class GPTCloneBench  {

public void primeFactor()  {
	
    input = sc.nextInt();
		
    for (num = 2;
		 num <= input;
		 num++)  {
		
        if (isPrime(num) && divide(num))  {
			
            factors.add(num);
				
            System.out.println("Adding a new int...");
				
        
			}
    
		}
    factors.forEach(System.out::println);
		

	}


}