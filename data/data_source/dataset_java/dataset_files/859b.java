public class GPTCloneBench  {

 private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = new HSSFFont (workbookNew);
		
    fontNew.setBoldWeightLevel (fontOld.getBoldweight ());
		
    fontNew.setCharacterSetIndex (fontOld.getCharSet ());
		
    fontNew.setColour (fontOld.getColor ());
		
    fontNew.setFontFamilyNameString (fontOld.getFontName ());
		
    fontNew.setFontSize (fontOld.getFontHeight ());
		
    fontNew.setItalic (fontOld.getItalic ());
		
    fontNew.setStrikeThrough (fontOld.getStrikeout ());
		
    fontNew.setTypeOffset (fontOld.getTypeOffset ());
		
    fontNew.setUnderlineStyle (fontOld.getUnderline ());
		
    return fontNew;
		

	}


}