 

package crud1;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import DB.*;
 
public class UpdateDelete extends HttpServlet {

    
    public void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter())
        {
          String code =request.getParameter("code");
          String Name =request.getParameter("name");
          String post =request.getParameter("post");
          String addr =request.getParameter("addr");
          String cont =request.getParameter("cont");
          String opr =request.getParameter("opr");
          DBConnection db=new DBConnection();
          db.stmt=db.con.createStatement();
          if(opr.equalsIgnoreCase("Update"))
        
          {
              
              int i=db.stmt.executeUpdate("update emp_info set ename='"+Name+"',epost='"+post+"',eaddr='"+addr+"',econt='"+cont+"' where ecode='"+code+"'");
          if(i>0)
              out.println("<h2>Record Updated");
          }
          else if (opr.equalsIgnoreCase("delete"))
          {
              int i=db.stmt.executeUpdate("delete from emp_info where ecode ="+code+"");
              if(i>0)
              {
                  out.println("<h3>Record Deleted Successfully</h3>");
              }
          }
        }          
            catch(Exception e)
                    {
                    e.printStackTrace();
                    }
            }
}