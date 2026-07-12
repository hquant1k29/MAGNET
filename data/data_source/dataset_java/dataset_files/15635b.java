public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] nums =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int theshold = 4;
		
    nums = java.util.Arrays.stream(nums).boxed().sorted().mapToInt(i -> i).toArray();
		
    for (int num : nums)  {
		
        if (num <= theshold) System.out.println("B = " + num);
			
        else System.out.println("C = " + num);
			
    
		}

	}


}