public class GPTCloneBench  {

	private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = workbookNew.createFont ();
		
    fontNew.setFamily (fontOld.getFamily ());
		
    fontNew.setBold (fontOld.getBold ());
		
    fontNew.setCharSet (fontOld.getCharSet ());
		
    fontNew.setColor (fontOld.getColor ());
		
    fontNew.setFontName (fontOld.getFontName ());
		
    fontNew.setFontHeightInPoints (fontOld.getFontHeightInPoints ());
		
    fontNew.setItalic (fontOld.getItalic ());
		
    fontNew.setStrikeout (fontOld.getStrikeout ());
		
    fontNew.setTypeOffset (fontOld.getTypeOffset ());
		
    fontNew.setUnderline (fontOld.getUnderline ());
		
    return fontNew;
		

	}


}