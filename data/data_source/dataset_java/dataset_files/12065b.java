public class GPTCloneBench  {

public static void duplication()  {
	
    int[] array = new int[20];
		
    int count = 0;
		
    HashSet<Integer> set = new HashSet<>();
		
    Random random = new Random();
		
    while (count < 20)  {
		
        int num = random.nextInt(100) + 1;
			
        if (!set.contains(num))  {
			
            set.add(num);
				
            array[count++] = num;
				
        
			}
    
		}

	}


}