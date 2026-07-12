public class GPTCloneBench  {

 private Font transform(HSSFFont fontOld)  {
	
    Font fontNew = this.workbookNew.createFont();
		
    fontNew.copyAttributesFrom(fontOld);
		
    return fontNew;
		

	}


}