public class GPTCloneBench  {

 private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = new HSSFFont (workbookNew);
		
    fontNew.setBoldnessValue (fontOld.getBoldweight ());
		
    fontNew.setCharacterSetValue (fontOld.getCharSet ());
		
    fontNew.setFontColourValue (fontOld.getColor ());
		
    fontNew.setFontNameValue (fontOld.getFontName ());
		
    fontNew.setFontSizeValue (fontOld.getFontHeight ());
		
    fontNew.setFontItalicValue (fontOld.getItalic ());
		
    fontNew.setFontStrikeOutValue (fontOld.getStrikeout ());
		
    fontNew.setFontTypeOffsetValue (fontOld.getTypeOffset ());
		
    fontNew.setFontUnderlineValue (fontOld.getUnderline ());
		
    return fontNew;
		

	}


}