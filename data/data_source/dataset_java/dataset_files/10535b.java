public class GPTCloneBench  {

public void sort(int[] input)  {
	
    int maxVal = Arrays.stream(input).max().getAsInt();
		
    int[] bucket = new int[maxVal + 1];
		    for (int i = 0;
		 i < bucket.length;
		 i++)
        bucket[i] = 0;
		    for (int i = 0;
		 i < input.length;
		 i++)
        bucket[input[i]]++;
		    int outPos = 0;
		
    for (int i = 0;
		 i < bucket.length;
		 i++)
        for (int j = 0;
		 j < bucket[i];
		 j++)
            input[outPos++] = i;
		    System.out.println(Arrays.toString(input));
		

	}


}