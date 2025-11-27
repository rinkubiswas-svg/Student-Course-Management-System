package app.api;

import app.dao.StudentDao;
import app.model.Student;
import com.google.gson.Gson;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/students")
public class StudentApiServlet extends HttpServlet {

    private final StudentDao dao = new StudentDao();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        List<Student> students = dao.getAllStudents();
        String json = gson.toJson(students);

        resp.getWriter().write(json);
    }
}
