public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String name = "CommitStripComic";
		
    
    IntStream stream = name.chars();
		
    Map<Character, Long> collect = stream.collect(HashMap::new, 
            (m,c) -> m.put((char)c, m.getOrDefault((char)c, 0L)+1), 
            Map::putAll);
		    collect.entrySet().stream()
        .filter(map -> map.getValue() > 1)
        .forEach(entry -> System.out.println(entry.getKey()+": "+entry.getValue()));
		

	}


}