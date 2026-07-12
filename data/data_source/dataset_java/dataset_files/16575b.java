public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    Scanner scanner = new Scanner(System.in);
		
    System.out.println("Enter the number of elements: ");
		
    int[] array = new int[scanner.nextInt()];
		
    System.out.println("Enter the elements: ");
		
    List<Integer> list = new ArrayList<>();
		
        for (int i = 0;
		 i < array.length;
		 i++)  {
		
            array[i] = scanner.nextInt();
			
            list.add(array[i]);
			
        
		}
    
    System.out.println("Highest Value in array: " + Collections.max(list));
		
    System.out.println("Smallest Value in array: " + Collections.min(list));
		

	}


}