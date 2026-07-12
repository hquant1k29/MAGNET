public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
    one = one.toLowerCase();
		
    two = two.toLowerCase();
		
    Map<Character, Integer> map = one.chars().boxed().collect(Collectors.groupingBy(i -> Character.valueOf((char)i.intValue()), Collectors.collectingAndThen(Collectors.counting(), Long::intValue)));
		
    map.forEach((k, v) -> map.put(k, -v));
		
    two.chars().mapToObj(i -> Character.valueOf((char)i.intValue())).forEach(k -> map.put(k, map.getOrDefault(k, 0) + 1));
		
    return !map.values().stream().anyMatch(i -> i != 0);
		

	}


}