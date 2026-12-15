package example.web;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public final class ExportController {
    private static final String EXPORT_ROOT = "/var/exports/";

    public void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        File file = new File(EXPORT_ROOT + request.getParameter("name"));
        response.getOutputStream().write(Files.readAllBytes(file.toPath()));
    }
}
