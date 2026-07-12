public class GPTCloneBench  {

public static void main(String[] args) {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    long[] counts = test.toLowerCase().chars()
        .filter(c -> "ao .".indexOf(c) >= 0)
        .collect(
            () -> new long[4],
            (a, c) ->  {
		a["ao .".indexOf(c)]++;
		},
            (a, b) ->  {
		for(int i = 0;
			 i < 4;
			 ++i) a[i] += b[i];
		});
		
    System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", counts[0], "O: ", counts[1], "Space: ", counts[2], "Dot: ", counts[3]);
		

	}


}