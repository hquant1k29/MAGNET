public class GPTCloneBench  {

public static void main(String[] args) {
	
    System.out.println("Enter number of elements: ");
		
    Scanner sc = new Scanner(System.in);
		
    int num = sc.nextInt();
		
    TreeSet<Integer> sortedSet = new TreeSet<>();
		
    System.out.println("Enter elements: ");
		
    for(int i=0;
		 i<num;
		 i++) sortedSet.add(sc.nextInt());
		
    System.out.println("Maximum: " + sortedSet.last());
		
    System.out.println("Minimum: " + sortedSet.first());
		

	}


}