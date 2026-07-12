public class GPTCloneBench  {

public static void main (String[] args)  {
	
    Stream.of(
        "1", "2016-06-22 07:18:45", "1", "2016-06-22 08:18:45",
        "1", "2016-06-22 09:18:45", "2", "2016-06-22 03:18:45",
        "2", "2016-06-22 04:18:45", "3", "2016-06-22 01:18:45"
    )
        .collect(HashMap::new,
                 (m, e) -> m.merge(e, e, 
                     (v1,v2) -> dateAsNo(v1) > dateAsNo(v2) ? v1 : v2),
                 HashMap::putAll)
        .entrySet()
        .stream()
        .forEach(System.out::println);
		

	}


}