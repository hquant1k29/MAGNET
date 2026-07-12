public class GPTCloneBench  {

private XSSFFont transform (HSSFFont fontOld)  {
	
    XSSFFont fontNew = this.workbookNew.createFont ();
		
    fontNew.setFontName (fontOld.getFontName ());
		
    fontNew.setFontHeight (fontOld.getFontHeight ());
		
    fontNew.setTypeOffset (fontOld.getTypeOffset ());
		
    fontNew.setBoldweight (fontOld.getBoldweight ());
		
    fontNew.setItalic (fontOld.getItalic ());
		
    fontNew.setUnderline (fontOld.getUnderline ());
		
    fontNew.setStrikeout (fontOld.getStrikeout ());
		
    fontNew.setCharSet (fontOld.getCharSet ());
		
    fontNew.setColor (fontOld.getColor ());
		
    return fontNew;
		

	}


}