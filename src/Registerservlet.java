import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/register")

public class Registerservlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String year = req.getParameter("year");

        if (name.isEmpty() || email.isEmpty() || year.isEmpty()) {
            res.getWriter().println(
                "<h3 style='color:red'><i>Error: All fields are required!</i></h3>"
            );
            return;
        }

        try {
            Connection con = DBaseconnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students (name, email, year) VALUES (?,?,?)"
            );
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, Integer.parseInt(year));
            ps.executeUpdate();

            // Cool feature: success message styled
            res.getWriter().println(
                "<h3 style='color:#2a9d8f'><b><i>Student Registered Successfully!</i></b></h3>"
            );

            con.close();
        } catch (Exception e) {
            res.getWriter().println("<h3 style='color:red'>" + e.getMessage() + "</h3>");
        }
    }
}
