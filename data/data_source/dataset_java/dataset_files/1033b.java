public class GPTCloneBench  {

private XSSFFont transform (HSSFFont fontOld)  {
	
    XSSFFont fontNew = this.workbookNew.createFont ();
		
    fontNew.setFontName (fontOld.getFontName ());
		
    fontNew.setFontHeight (fontOld.getFontHeight ());
		
    fontNew.setItalic (fontOld.getItalic ());
		
    fontNew.setStrikeout (fontOld.getStrikeout ());
		
    fontNew.setUnderline (fontOld.getUnderline ());
		
    fontNew.setBoldweight (fontOld.getBoldweight ());
		
    fontNew.setCharSet (fontOld.getCharSet ());
		
    fontNew.setColor (fontOld.getColor ());
		
    fontNew.setTypeOffset (fontOld.getTypeOffset ());
		
    fontNew.setFontHeightInPoints(24);
		
    return fontNew;
		

	}


}