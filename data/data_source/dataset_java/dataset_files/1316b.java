public class GPTCloneBench  {

 private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = new HSSFFont(workbookNew);
		
    fontNew.setBold(fontOld.getBoldweight ());
		 
    fontNew.setCharSet (fontOld.getCharSet ());
		
    fontNew.setFontColor (fontOld.getColor ());
		
    fontNew.setFontName (fontOld.getFontName ());
		
    fontNew.setFontSize (fontOld.getFontHeight ());
		
    fontNew.setFontStyle (fontOld.getItalic ());
		
    fontNew.setStrikeThrough (fontOld.getStrikeout ());
		
    fontNew.setTextSuperscript (fontOld.getTypeOffset ());
		
    fontNew.setUnderlineStyle (fontOld.getUnderline ());
		
    return fontNew;
		 

	}


}