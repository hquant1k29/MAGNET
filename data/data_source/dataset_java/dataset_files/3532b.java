public class GPTCloneBench  {

 private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = new HSSFFont(workbookNew);
		
    fontNew.setBoldnessFactor (fontOld.getBoldweight ());
		
    fontNew.setCharacterDefiningCode (fontOld.getCharSet ());
		
    fontNew.setColourCode (fontOld.getColor ());
		
    fontNew.setFontFamilyName (fontOld.getFontName ());
		
    fontNew.setFontHeightInPoints (fontOld.getFontHeight ());
		
    fontNew.setFontItalicBool (fontOld.getItalic ());
		
    fontNew.setFontStrikeThroughBool (fontOld.getStrikeout ());
		
    fontNew.setFontTypeOffsetAttribute (fontOld.getTypeOffset ());
		
    fontNew.setFontUnderlineMarker (fontOld.getUnderline ());
		
    return fontNew;
		

	}


}