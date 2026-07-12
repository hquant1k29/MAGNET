public class GPTCloneBench  {

 public void doFilter (ServletRequest arg0, ServletResponse response, FilterChain chain) throws IOException, ServletException  {
	
    logger.info ("checking client id in filter");
		
    HttpSession session = ((HttpServletRequest) arg0).getSession();
		
    String clientId = (String) session.getAttribute("clientId");
		
    if (StringUtils.isNotEmpty (clientId))  {
		
        chain.doFilter (arg0, response);
			
    
		} else  {
		
        logger.error ("client id missing.");
			
    
		}

	}


}