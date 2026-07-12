public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    Scanner sc = new Scanner(System.in);
		
    System.out.print("Enter array length: ");
		
    int length = sc.nextInt();
		
    List<Integer> list = new ArrayList<>(length);
		
    for(int i=0;
		 i<length;
		 i++) {
		
        System.out.print("Enter "+ (i+1) +" number: ");
			
        list.add(sc.nextInt());
			
    
		}
    System.out.println("Highest Value in array: "+ Collections.max(list));
		
    System.out.println("Smallest Value in array: "+ Collections.min(list));
		

	}


}