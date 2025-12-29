import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.http.Httpservlet;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/show_all")

public class Showstudentservlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.getWriter().println("<h2><i>Registered Students</i></h2>");
        res.getWriter().println(
            "<table border='1' cellpadding='8'>" +
            "<tr><th>ID</th><th>Name</th><th>Email</th><th>Year</th></tr>"
        );

        try {
            Connection con = DBaseconnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, name, email, year FROM students");

            while (rs.next()) {
                res.getWriter().println(
                    "<tr><td style='color:#264653'><b>" + rs.getInt("id") + "</b></td>" +
                    "<td>" + rs.getString("name") + "</td>" +
                    "<td><i>" + rs.getString("email") + "</i></td>" +
                    "<td>" + rs.getInt("year") + "</td></tr>"
                );
            }

            res.getWriter().println("</table>");
            con.close();
        } catch (Exception e) {
            res.getWriter().println("<h3 style='color:red'>" + e.getMessage() + "</h3>");
        }
    }
}
