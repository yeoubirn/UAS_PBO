public class Invoice {
    private static final double TARIF_PAJAK = 0.11;   // PPN 11%

    private String noInvoice;
    private double subtotal;
    private double pajak;
    private double total;

    public Invoice(String noInvoice, double subtotal) {
        if (subtotal < 0) {
            throw new IllegalArgumentException("Subtotal tidak boleh negatif");
        }
        this.noInvoice = noInvoice;
        this.subtotal = subtotal;
        this.pajak = subtotal * TARIF_PAJAK;
        this.total = hitungTotal();
    }

    public double hitungTotal() {
        return subtotal + pajak;
    }

    public String getNoInvoice() { return noInvoice; }
    public double getSubtotal() { return subtotal; }
    public double getPajak() { return pajak; }
    public double getTotal() { return total; }

    public String cetak() {
        return "=== INVOICE " + noInvoice + " ===\n"
             + String.format("Subtotal : Rp%.0f%n", subtotal)
             + String.format("Pajak 11%%: Rp%.0f%n", pajak)
             + String.format("Total    : Rp%.0f", total);
    }
}