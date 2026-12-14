package e2e.eng3057;

import java.util.List;
import javax.servlet.http.HttpServletRequest;

public final class ReportController {
    private final ReportDao reports;

    public ReportController(ReportDao reports) {
        this.reports = reports;
    }

    public List<String> list(HttpServletRequest request) throws Exception {
        return reports.findByOwner(request.getParameter("owner"));
    }
}
