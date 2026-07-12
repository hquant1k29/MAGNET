public class GPTCloneBench  {

 protected void sublayout (int maxWidth, int maxHeight)  {
	
    int currX = 0;
		
    int currY = 0;
		
    Field currField = this.getField (0);
		
    ScreenConfig screenConfig = ScreenConfig.getInstance();
		
    if(screenConfig.getScreen() == ScreenConfig.SCREEN_320_240) {
		
        currX = 5;
			
        currY = 3;
			
    
		}
    else if(screenConfig.getScreen() == ScreenConfig.SCREEN_480_360 || screenConfig.getScreen() == ScreenConfig.SCREEN_480_320) {
		
        currX = 5;
			
        currY = 1;
			
    
		}
    setPositionChild (currField, currX, currY);
		
    layoutChild (currField, currField.getPreferredWidth (), currField.getPreferredHeight ());
		
    setExtent (getPreferredWidth (), getPreferredHeight ());
		

	}


}