public class GPTCloneBench  {

 protected void sublayout (int maxWidth, int maxHeight)  {
	
    int screenType = ScreenConfig.getInstance().getScreen();
		
    if (screenType != ScreenConfig.SCREEN_320_240 
            && screenType != ScreenConfig.SCREEN_480_320 
            && screenType != ScreenConfig.SCREEN_480_360)  {
		
        throw new IllegalArgumentException('Illegal screen type');
			
    
		}
    setPositionChild (this.getField(0), 5, screenType == ScreenConfig.SCREEN_320_240 ? 3 : 1);
		
    layoutChild (this.getField(0), this.getField(0).getPreferredWidth (), this.getField(0).getPreferredHeight ());
		
    setExtent (this.getPreferredWidth (), this.getPreferredHeight ());
		

	}


}