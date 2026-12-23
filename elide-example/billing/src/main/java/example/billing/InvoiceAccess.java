package example.billing;

public final class InvoiceAccess {
    public boolean canRead(User user, Invoice invoice) {
        return user != null && invoice != null
            && user.tenantId() != null && user.tenantId().equals(invoice.tenantId())
            && (user.isBillingAdmin() || user.id().equals(invoice.ownerId()));
    }

    public record User(String id, String tenantId, boolean isBillingAdmin) { }
    public record Invoice(String id, String tenantId, String ownerId) { }
}
