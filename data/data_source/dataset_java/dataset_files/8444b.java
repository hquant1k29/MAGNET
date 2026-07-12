public class GPTCloneBench  {

public void primeFactor()  {
	
    input = sc.nextInt();
		
    num = 2;
		
    while (num <= input)  {
		
        if (isPrime(num))  {
			
            if (divide(num))  {
				
                factors.add(num);
					
                System.out.println("Adding a new int...");
					
            
				}
        
			}
        num++;
			
    
		}
    Collections.sort(factors);
		
    for (Integer element: factors)  {
		
        System.out.println(element);
			
    
		}

	}


}