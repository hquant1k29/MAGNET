public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    CodilityTest t1 = new CodilityTest();
		
    int [] ipArray =  {
		1, 2, - 3, 4, - 5, - 11, - 2, 3, - 4, 5
		};
    int count = 0;
		
    for (int num : ipArray) {
		
        if (t1.getOutput(num) > 0) {
			
            count++;
				
        
			}
    
		}
    System.out.println(count);
		
    int [] IPArray = new int[0];
		
    CodilityTest t2 = new CodilityTest();
		
    t2.getOutput(IPArray);
		

	}


}