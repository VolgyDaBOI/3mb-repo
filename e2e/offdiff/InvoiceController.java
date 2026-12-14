package e2e.offdiff;

import java.util.List;
import javax.servlet.http.HttpServletRequest;

public final class InvoiceController {
    private final InvoiceDao invoices;

    public InvoiceController(InvoiceDao invoices) {
        this.invoices = invoices;
    }

    public List<String> list(HttpServletRequest request, String signedInCustomer) throws Exception {
        return invoices.findByCustomer(CustomerSource.read(request, signedInCustomer));
    }
}
