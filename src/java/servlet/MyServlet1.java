// progam to creating of Servlet by implimenting javax.servlet.Servlet interface
package servlet;
 import javax.servlet.*;
import java.io.*;
public class MyServlet1 implements Servlet
{
public void init(ServletConfig config)//override
{
System.out.println("Servlet is initialized");
}
public void service (ServletRequest request,ServletResponse response)
{
try
{
PrintWriter out=response.getWriter();
out.println("<html><head><title> this is generic Servlet</title></head>");
out.println("<body bgcolor=lightblue><h1>Generic Servlet and Life Cycle</h1>");
out.println("<h2>init(),service(),distroy() are servlet Life CycleMethod</h2>");
out.println("/body></html>");

}
catch(Exception e)
{
e.printStackTrace();
}
}
public void destroy()
{
System.out.println("Servlet is Closed");
}
public String getServletInfo()
{
return"Analyze Infotech";
}
public ServletConfig getServletConfig()
{
return null;
}

 }