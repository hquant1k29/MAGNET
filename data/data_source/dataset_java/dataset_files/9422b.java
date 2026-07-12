public class GPTCloneBench  {

public static void main(String[] args)  {
	
    ArrayList<Integer> list = new ArrayList<>(5);
		
    Scanner scan = new Scanner(System.in);
		
    for (int i = 0;
		 i < 5;
		 i++)  {
		
        System.out.print("Enter number " + (i + 1) + ": ");
			
        list.add(scan.nextInt());
			
    
		}
    for (int i = 0;
		 i < 5;
		 i++) System.out.println("Number " + (i + 1) + ": " + list.get(i));
		

	}


}