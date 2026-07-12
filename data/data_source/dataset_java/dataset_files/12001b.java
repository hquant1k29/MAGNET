public class GPTCloneBench  {

public static void main(String[] args) {
	
    Scanner sc = new Scanner(System.in);
		
    System.out.println("Enter the number of elements: ");
		
    List<Integer> list = new ArrayList<>();
		
    for(int i = 0;
		 i < sc.nextInt();
		 i++) {
		
        list.add(sc.nextInt());
			
    
		}
    System.out.println("Highest value: " + list.stream().max(Integer::compare).get());
		
    System.out.println("Lowest value: " + list.stream().min(Integer::compare).get());
		

	}


}