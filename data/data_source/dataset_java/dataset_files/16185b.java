public class GPTCloneBench  {

public static void main(String[] args) {
	
    Scanner sc = new Scanner(System.in);
		
    System.out.println("Enter the number of elements: ");
		
    ArrayList<Integer> list = new ArrayList<>();
		
    int n = sc.nextInt();
		
    System.out.println("Enter the elements: ");
		
    for(int i=0;
		 i<n;
		 i++) {
		
        list.add(sc.nextInt());
			
    
		}
    System.out.println("Highest value in array: "+ (Collections.max(list)));
		
    System.out.println("Lowest value in array: "+ (Collections.min(list)));
		

	}


}