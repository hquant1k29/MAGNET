public class GPTCloneBench  {

public static String getDurationBreakdown(long millis)  {
	
    String[] units =  {
		"Days", "Hours", "Minutes", "Seconds"
		};
    long[] values = new long[units.length];
		
    if (millis < 0)  {
		
        throw new IllegalArgumentException("Duration must be greater than zero!");
			
    
		}
    Duration duration = Duration.ofMillis(millis);
		
    values[0] = duration.toDays();
		
    duration = duration.minusDays(values[0]);
		
    values[1] = duration.toHours();
		
    duration = duration.minusHours(values[1]);
		
    values[2] = duration.toMinutes();
		
    duration = duration.minusMinutes(values[2]);
		
    values[3] = duration.getSeconds();
		
    return IntStream.range(0, units.length).filter(i -> values[i] != 0).mapToObj(i -> values[i] + " " + units[i]).collect(Collectors.joining(" "));
		

	}


}