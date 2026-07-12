public class GPTCloneBench  {

 private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = workbookNew.createFont ();
		
    fontNew.setBoldnessFactor (fontOld.getBoldweight ());
		
    fontNew.setCharacterSet (fontOld.getCharSet ());
		
    fontNew.setColor (fontOld.getColor ());
		
    fontNew.setFontFamily (fontOld.getFontName ());
		
    fontNew.setHeight (fontOld.getFontHeight ());
		
    fontNew.setItalicized (fontOld.getItalic ());
		
    fontNew.setStrikethrough (fontOld.getStrikeout ());
		
    fontNew.setTypeOffset (fontOld.getTypeOffset ());
		
    fontNew.setUnderline (fontOld.getUnderline ());
		
    return fontNew;
		

	}


}