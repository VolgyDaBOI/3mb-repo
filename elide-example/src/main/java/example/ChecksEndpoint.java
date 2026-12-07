package example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/api/checks/doc")
public class ChecksEndpoint extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        byte[] doc = Files.readAllBytes(Paths.get("/srv/elide/check-docs/" + name));
        response.getOutputStream().write(doc);
    }
}

// staging check 1

// staging check 2
