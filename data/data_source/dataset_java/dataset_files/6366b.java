public class GPTCloneBench  {

 public static void main(String...a) {
	
        System.out.print("Enter the String: ");
		
        Scanner sc= new Scanner(System.in);
		
        String st= sc.nextLine();
		
        int[] ar= new int[256];
		
        HashMap <Character, Integer> map = new HashMap<>();
		        for(int i=0;
		i<st.length();
		i++) {
		
            ar[st.charAt(i)]= ar[st.charAt(i)]+1;
			
            map.put(st.charAt(i), ar[st.charAt(i)]);
			
        
		}
        for(int i=0;
		i<256;
		i++) {
		
            char ch = (char) i;
			
            if(map.containsKey(ch)) {
			
                System.out.print(map.get(ch)+" "+ ch +" ");
				
            
			}
        
		}

	}


}