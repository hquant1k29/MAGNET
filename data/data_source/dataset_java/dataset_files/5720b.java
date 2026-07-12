public class GPTCloneBench  {

public static int [] sort (int [] numbers, int digit)  {
	
    if (numbers.length == 0 || digit <= 0) return numbers;
		
    LinkedList<LinkedList<Integer>> space = new LinkedList<>();
		
    for (int i=0;
		 i<10;
		 i++)  {
		
        space.add(new LinkedList<Integer>());
			
    
		}
    int [] len = new int [10];
		
    int i, j = 0;
		
    for (j = 0;
		 j < numbers.length;
		 j ++)  {
		
        i = (numbers [j] / digit) % 10;
			
        len [i] ++;
			
        space.get(i).add(numbers[j]);
			
    
		}
    for (i = 0;
		 i < 10;
		 i ++)  {
		
        int [] bucket = new int [len [i]];
			
        for (int k = 0;
			
        k < len [i];
			 k ++) bucket [k] = space.get(i).get(k);
			
        space.get(i) = sort (bucket, digit / 10);
			
    
		}
    int k = 0;
		
    for (i = 0;
		 i < 10;
		 i ++)  {
		
        for (j = 0;
			 j < len [i];
			 j ++)  {
			
            numbers [k] = space.get(i).get(j);
				
            k ++;
				
        
			}
    
		}
    return numbers;
		

	}


}