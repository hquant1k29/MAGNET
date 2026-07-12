public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Integer[] arr =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int tval = 4;
		
    java.util.Set<Integer> set1 = new java.util.HashSet<>();
		
    java.util.Set<Integer> set2 = new java.util.HashSet<>();
		
    for (int i: arr)  {
		
        if (i <= tval) set1.add(i);
			
        else set2.add(i);
			
    
		}
    set1.forEach(e -> System.out.println("B = " + e));
		
    set2.forEach(e -> System.out.println("C = " + e));
		

	}


}