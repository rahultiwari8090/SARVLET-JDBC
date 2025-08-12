 

package crud1;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

 
public class EmpRegConf1 extends HttpServlet {
   
     
     
   public void  service(HttpServletRequest request, HttpServletResponse response)
          
    {
        response.setContentType("text/html;charset=UTF-8");
        try(PrintWriter out = response.getWriter()) 
        {
            String code=request.getParameter("code");
            String name=request.getParameter("name");
            String addr=request.getParameter("addr");
            String post=request.getParameter("post");
            String contact=request.getParameter("cont");
            DB.DBConnection db=new DB.DBConnection();
            db.stmt=db.con.createStatement();
            int i=db.stmt.executeUpdate("insert into emp_info(ecode,ename,epost,eaddr,econt) value('"+code+"','"+name+"','"+post+"','"+addr+"','"+contact+"')");
            
            {
          out.println("<h2>Empoyee Registered Successfully</h2>");
        }
        }
         catch(Exception e)
                 {
                 e.printStackTrace();
                 }
             
        }
    }

     

