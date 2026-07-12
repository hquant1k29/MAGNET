public class GPTCloneBench  {

public void type(CharSequence chars, int ms)  {
	
    ms = ms < 0 ? 0 : ms;
		
    for (char c : chars.toString().toCharArray())  {
		
        AWTKeyStroke ks = getKeyStroke(c);
			
        int key = ks.getKeyCode();
			
        boolean isShift = Character.isUpperCase(c) || ks.getModifiers() == SHIFT_DOWN_MASK + 1;
			
        robot.typeKeyWithPossibleModifier(key, isShift, ms);
			
    
		}

	}


}