public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int key = 4;
		
    int[] intArray =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    java.util.List<Integer> list = new java.util.ArrayList<>();
		
    for (int i : intArray)  {
		
        if (i <= key) list.add(i);
			
    
		}
    list.forEach(n -> System.out.println("B = " + n));
		
    for (int i : intArray)  {
		
        if (i > key) list.add(i);
			
    
		}
    list.forEach(n -> System.out.println("C = " + n));
		

	}


}