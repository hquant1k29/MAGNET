public class GPTCloneBench  {

 public ResponseEntity<?> match(@PathVariable long matchId, @RequestBody Product p, HttpServletRequest request, HttpServletResponse response)  {
	
    try  {
		
        service.updateProductByMatchId(matchId, p);
			
    
		} catch (Exception ex)  {
		
        return new ResponseEntity<String>(HttpStatus.BAD_REQUEST);
			
    
		}
    return new ResponseEntity(p, HttpStatus.OK);
		

	}

}