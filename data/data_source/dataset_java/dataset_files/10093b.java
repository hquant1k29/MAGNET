public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] numList =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int constraint = 4;
		
    java.util.Map<Boolean, java.util.List<Integer>> partitioned = java.util.Arrays.stream(numList)
            .boxed()
            .collect(java.util.stream.Collectors.partitioningBy(n -> n <= constraint));
		
    partitioned.get(true).forEach(n -> System.out.println("B = " + n));
		
    partitioned.get(false).forEach(n -> System.out.println("C = " + n));
		

	}


}