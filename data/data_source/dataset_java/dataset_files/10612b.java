public class GPTCloneBench  {

public static void main (String args [])  {
	
    Scanner input = new Scanner(System.in);
		
    System.out.println("Enter the size of the array: ");
		
    int l = input.nextInt();
		
    Integer [] a = new Integer[l];
		
    System.out.println("Enter elements of the array: ");
		
    for (int i = 0;
		 i < l;
		 i++)  {
		
        a[i] = input.nextInt();
			
    
		}
    List<Integer> list = Arrays.asList(a);
		
    Collections.sort(list);
		
    list.stream().distinct().forEach(System.out::println);
		

	}


}