public class GPTCloneBench  {

 public static void main(String[] args)  {
	
        HashMap<Integer, Integer> hm = new HashMap<>();
		
        System.out.println("Enter an String");
		
        Scanner sc = new Scanner(System.in);
		
        String s1 = sc.nextLine();
		
 
        for (int i = 0;
		 i < s1.length();
		 i++)  {
		
            if (hm.containsKey(s1.charAt(i)))  {
			
                hm.put(i, hm.get(s1.charAt(i)) + 1);
				
            
			} else  {
			
                hm.put(i, 1);
				
            
			}
        
		}
        System.out.println("The Characters are:" + hm);
		

	}


}