public class GPTCloneBench  {

public static void main (String args []) throws Exception  {
	 
    Scanner s = new Scanner(System.in);
		
    System.out.println("Enter size of array: ");
		
    int size = s.nextInt();
		
    ArrayList<Integer> list = new ArrayList<>(size);
		
    for (int i = 0;
		 i < size;
		 i++)  {
		
        System.out.println("Enter element: ");
			
        list.add(s.nextInt());
			
    
		}
    list.stream().sorted().distinct().forEach(System.out::println);
		

	}


}