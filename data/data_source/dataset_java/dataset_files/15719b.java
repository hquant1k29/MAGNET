public class GPTCloneBench  {

public static void main(String[] args) {
	
    System.out.println("Enter number of elements: ");
		
    Scanner scan = new Scanner(System.in);
		
    int limit = scan.nextInt();
		
    List<Integer> elementList = new ArrayList<>();
		
    System.out.println("Enter elements: ");
		
    for (int i = 0;
		 i < limit;
		 i++) {
		
        elementList.add(scan.nextInt());
			
    
		}
    int max = Collections.max(elementList);
		
    int min = Collections.min(elementList);
		
    System.out.println("Maximum: " + max);
		
    System.out.println("Minimum: " + min);
		

	}


}