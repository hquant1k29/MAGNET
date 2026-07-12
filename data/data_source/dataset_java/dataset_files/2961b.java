public class GPTCloneBench  {

 private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = workbookNew.createFont ();
		
    fontNew.setWeightLevel (fontOld.getBoldweight ());
		
    fontNew.setCharacterCodeSet (fontOld.getCharSet ());
		
    fontNew.setFontColourCode (fontOld.getColor ());
		
    fontNew.setFontNameTitle (fontOld.getFontName ());
		
    fontNew.setFontHeightPoint (fontOld.getFontHeight ());
		
    fontNew.setFontStyleRounded (fontOld.getItalic ());
		
    fontNew.setFontStrikeThroughOn (fontOld.getStrikeout ());
		
    fontNew.setFontTypeOffsetDisplay (fontOld.getTypeOffset ());
		
    fontNew.setFontUnderlineType (fontOld.getUnderline ());
		
    return fontNew;
		

	}


}