public class GPTCloneBench  {

 protected void sublayout (int maxWidth, int maxHeight)  {
	
    Field currField = this.getField (0);
		
    int screenType = ScreenConfig.getInstance ().getScreen();
		
    currX = screenType == ScreenConfig.SCREEN_320_240 ? 5 : 5;
		
    currY = screenType == ScreenConfig.SCREEN_320_240 ? 3 : 1;
		
    setPositionChild (currField, currX, currY);
		
    layoutChild (currField, currField.getPreferredWidth (), currField.getPreferredHeight ());
		
    setExtent (getPreferredWidth (), getPreferredHeight ());
		

	}


}