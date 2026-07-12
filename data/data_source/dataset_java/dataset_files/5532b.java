public class GPTCloneBench  {

protected void sublayout (int maxWidth, int maxHeight)  {
	
    int currX = 0;
		
    int currY = 0;
		
    Field currField;
		
    currField = this.getField (0);
		
    if (ScreenConfig.getInstance ().getScreen () == ScreenConfig.SCREEN_320_240)  {
		
        currX = 5;
			
        currY = 3;
			
    
		} else if (ScreenConfig.getInstance ().getScreen () == ScreenConfig.SCREEN_480_360 || ScreenConfig.getInstance ().getScreen () == ScreenConfig.SCREEN_480_320)  {
		
        currX = 5;
			
        currY = 1;
			
    
		}
    this.setPositionChild (currField, currX, currY);
		
    this.layoutChild (currField, currField.getPreferredWidth (), currField.getPreferredHeight ());
		
    setExtent (this.getPreferredWidth (), this.getPreferredHeight ());
		

	}


}