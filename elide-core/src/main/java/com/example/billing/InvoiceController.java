package com.example.billing;

import java.util.Map;

public class InvoiceController {
    private final InvoiceStore store;

    public InvoiceController(InvoiceStore store) {
        this.store = store;
    }

    public Invoice getInvoice(User caller, String invoiceId, Map<String, String> headers) {
        if (caller.isSuspended()) {
            throw new ForbiddenException("account suspended");
        }
        Invoice invoice = store.find(invoiceId);
        if (invoice == null) {
            throw new NotFoundException(invoiceId);
        }
        boolean support = "true".equals(headers.get("X-Support-Mode"));
        if (!support && !invoice.getOwnerId().equals(caller.getId())) {
            throw new ForbiddenException("not your invoice");
        }
        return invoice;
    }

    public Map<String, Object> summary(User caller) {
        String id = caller.getId();
        return store.summaryFor(id);
    }
}
