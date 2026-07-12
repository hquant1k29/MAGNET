public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] array =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int target = 4;
		
    java.util.List<Integer> list1 = new java.util.ArrayList<>();
		
    java.util.List<Integer> list2 = new java.util.ArrayList<>();
		
    for (int num : array)  {
		
        if (num <= target) list1.add(num);
			
        else list2.add(num);
			
    
		}
    list1.forEach(e -> System.out.println("B = " + e));
		
    list2.forEach(e -> System.out.println("C = " + e));
		

	}


}