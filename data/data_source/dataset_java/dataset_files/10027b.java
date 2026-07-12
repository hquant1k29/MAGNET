public class GPTCloneBench  {

public static String decrypt(final String msg)  {
	
    return Pattern.compile ("((\\d\\d)(#)|(\\d))").matcher (msg).results()
        .map(matchResult -> String.valueOf((char) ((Integer.parseInt(matchResult.group(matchResult.group(2) == null ? 1:2)) + 'a') - 1)))
        .collect(Collectors.joining());
		

	}


}