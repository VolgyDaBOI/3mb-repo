package e2e.offdiff;

import javax.servlet.http.HttpServletRequest;

public final class CustomerSource {
    private CustomerSource() {
    }

    public static String read(HttpServletRequest request, String signedInCustomer) {
        if (InvoiceSettings.CUSTOMER_FROM_QUERY) {
            return request.getParameter("customer");
        }
        return signedInCustomer;
    }
}
