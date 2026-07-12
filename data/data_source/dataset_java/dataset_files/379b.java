public class GPTCloneBench  {

private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = workbookNew.createFont ();
		
    fontNew.setFontHeight (fontOld.getFontHeight ());
		
    fontNew.setFontName (fontOld.getFontName ());
		
    fontNew.setCharSet (fontOld.getCharSet ());
		
    fontNew.setTypeOffset (fontOld.getTypeOffset ());
		
    fontNew.setUnderline (fontOld.getUnderline ());
		
    fontNew.setBoldweight (fontOld.getBoldweight ());
		
    fontNew.setColor (fontOld.getColor ());
		
    fontNew.setStrikeout (fontOld.getStrikeout ());
		
    fontNew.setItalic (fontOld.getItalic ());
		
    return fontNew;
		

	}


}