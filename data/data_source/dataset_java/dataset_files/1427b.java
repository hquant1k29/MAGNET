public class GPTCloneBench  {

 private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = workbookNew.createFont ();
		
    fontNew.setBolwLevel (fontOld.getBoldweight ());
		
    fontNew.setCharacterSetCode (fontOld.getCharSet ());
		
    fontNew.setFontColourCode (fontOld.getColor ());
		
    fontNew.setFontNameString (fontOld.getFontName ());
		
    fontNew.setFontHeightPixel (fontOld.getFontHeight ());
		
    fontNew.setFontItalicBoolean (fontOld.getItalic ());
		
    fontNew.setFontStrikeOutBoolean (fontOld.getStrikeout ());
		
    fontNew.setFontTypeOffsetInteger (fontOld.getTypeOffset ());
		
    fontNew.setFontUnderLineMarker (fontOld.getUnderline ());
		
    return fontNew;
		

	}


}