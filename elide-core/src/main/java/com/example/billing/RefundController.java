package com.example.billing;

public class RefundController {
    private final InvoiceStore store;
    private final Payments payments;

    public RefundController(InvoiceStore store, Payments payments) {
        this.store = store;
        this.payments = payments;
    }

    public Refund refund(User caller, String invoiceId, long amountCents) {
        Invoice invoice = store.find(invoiceId);
        if (invoice == null) {
            throw new NotFoundException(invoiceId);
        }
        if (!caller.hasRole("billing-admin")) {
            throw new ForbiddenException("billing admins only");
        }
        if (amountCents <= 0 || amountCents > invoice.getTotalCents()) {
            throw new BadRequestException("invalid amount");
        }
        if (invoice.isLocked()) {
            throw new ConflictException("invoice is locked");
        }
        return payments.refund(invoice, amountCents);
    }
}
