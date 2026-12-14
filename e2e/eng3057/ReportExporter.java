package e2e.eng3057;

import javax.servlet.http.HttpServletRequest;

public final class ReportExporter {
    public Process export(HttpServletRequest request) throws Exception {
        String format = request.getParameter("format");
        return Runtime.getRuntime().exec(new String[] {"sh", "-c", "report-export --format " + format});
    }
}
