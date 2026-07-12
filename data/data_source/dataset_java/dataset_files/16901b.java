public class GPTCloneBench  {

public static void main(String[] args) {
	
    System.out.println("Enter number of elements: ");
		
    Scanner sc = new Scanner(System.in);
		
    int n = sc.nextInt();
		
    List<Integer> arrList = new ArrayList<>();
		
    System.out.println("Enter elements: ");
		
    for(int i=0;
		 i<n;
		 i++) arrList.add(sc.nextInt());
		
    Collections.sort(arrList);
		
    System.out.println("Maximum: " + arrList.get(arrList.size() - 1));
		
    System.out.println("Minimum: " + arrList.get(0));
		

	}


}