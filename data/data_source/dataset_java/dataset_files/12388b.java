public class GPTCloneBench  {

public static void main (String args []) throws IOException  {
	
    BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		
    int len = Integer.parseInt(bf.readLine());
		
    int[] nums = new int[len];
		
    for(int i=0;
		 i<len;
		 i++) nums[i] = Integer.parseInt(bf.readLine());
		
    System.out.println(Arrays.stream(nums).sorted().distinct().mapToObj(String::valueOf).collect(Collectors.joining(" ")));
		

	}


}