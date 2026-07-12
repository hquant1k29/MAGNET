public class GPTCloneBench  {

private static String decrypt (final String s)  {
	
    final List < Integer > crypt = new ArrayList < > ();
		
    final String [] parts = s.split ("#");
		
    parts.stream().forEach(part ->  {
		
        int indexEnd = part.length() > 2 ? part.length() - 2: (! s.endsWith ("#")) ? part.length() : 0;
			
        IntStream.range(0, indexEnd).forEach(i -> crypt.add(Integer.valueOf(part.substring(i, i+1))));
			
        if (indexEnd< part.length ())  {
			
            crypt.add (Integer.valueOf (part.substring (indexEnd, part.length ())));
				
        
			}
    
		});
		    return crypt.stream().map(x -> (char) ('a' + x - 1)).collect(Collectors.joining(""));
		

	}


}