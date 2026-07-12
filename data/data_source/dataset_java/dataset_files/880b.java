public class GPTCloneBench  {

public static int score (final String geneA, final String geneB)  {
	
    final char [] genomeA;
		
    final char [] genomeB;
		
    final int similarityScore;
		
    genomeA = geneA.toCharArray ();
		
    genomeB = geneB.toCharArray ();
		
    similarityScore = score (genomeA, genomeB, 0, 0);
		
    return (similarityScore);
		

	}


}