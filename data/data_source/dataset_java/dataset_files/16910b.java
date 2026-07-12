public class GPTCloneBench  {

protected void sublayout (int maxWidth, int maxHeight)  {
	
    Field currField = getField (0);
		    // ternary condition to set the position
    int position[] = ScreenConfig.getInstance().getScreen()
                      ==ScreenConfig.SCREEN_320_240? new int[] {
		5,3
		} 
                                                   : new int[] {
		5,1
		};
    setPositionChild(currField, position[0], position[1]);
		
    layoutChild(currField, currField.getPreferredWidth(), currField.getPreferredHeight());
		
    setExtent(getPreferredWidth (), getPreferredHeight ());
		

	}


}