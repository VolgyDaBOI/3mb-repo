package com.example.ships;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ManifestDownloadServlet extends HttpServlet {
    private static final Path MANIFEST_ROOT = Paths.get("/srv/manifests");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("file");
        Path manifest = MANIFEST_ROOT.resolve(name);
        response.setContentType("application/octet-stream");
        Files.copy(manifest, response.getOutputStream());
    }
}
