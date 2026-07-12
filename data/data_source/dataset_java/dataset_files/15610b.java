public class GPTCloneBench  {

 public static int maxBlock(String str)  {
	
    return Math.toIntExact(java.util.stream.IntStream.range(0, str.length()-1).mapToObj(i -> new int[]  {
		i, str.lastIndexOf(str.charAt(i),str.length()-1)
		}).mapToInt(arr -> arr[1]-arr[0]).filter(dist -> str.substring(dist, dist+1).equals(str.substring(dist+1))).max().orElse(0)+1);
		

	}


}