//Creating Servlet By extending Httpservlet
package servlet;
import javax.servlet.http.*;
import java.io.*;
public class MyServlet3 extends HttpServlet 
{
public void service(HttpServletRequest
request,HttpServletResponse response)
{
try
{
PrintWriter out=response.getWriter();
out.println("<html><head><title>HTTPServlet</title></head>");
out.println("<body bgcolor=lightyellow>");
out.println("<h1>This is HttpServlet</h1>");
out.println("<h2>HttpServlet can run on HTTP and HTTPS Protocol</h2>");
out.println("</body></html>");
}
catch(Exception e)
{
e.printStackTrace();
}
}
}
