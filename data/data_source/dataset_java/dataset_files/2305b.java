public class GPTCloneBench  {

private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = workbookNew.createFont ();
		
    fontNew.setBoldweight (fontOld.getBold());
		
    fontNew.setCharSet (fontOld.getCharSet ());
		
    fontNew.setColor (fontOld.getColor ());
		
    fontNew.setFontName(fontOld.getName ());
		
    fontNew.setFontHeight (fontOld.getHeight ());
		
    fontNew.setItalic (fontOld.getItalic ());
		
    fontNew.setStrikeout (fontOld.isStrikethrough ());
		
    fontNew.setTypeOffset (fontOld.getTypeOffset ());
		
    fontNew.setUnderline (fontOld.getUnderline ());
		
    return fontNew;
		

	}


}