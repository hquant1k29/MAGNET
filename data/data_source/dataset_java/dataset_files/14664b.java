public class GPTCloneBench  {

private void transform(HSSFCell cOld, XSSFCell cNew)  {
	
    addCommentFromOld(cOld, cNew);
		
    applyStyleTransfer(cOld, cNew);
		
    transferCellValues(cOld, cNew);
		

	}


}