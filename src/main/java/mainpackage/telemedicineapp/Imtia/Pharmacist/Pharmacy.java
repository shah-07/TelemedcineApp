package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.Imtia.Patient.Patient;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bill;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bills;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;

// The medicine stock and the orders patients make from it
public class Pharmacy {
    public static final String STOCK_FILE = "Medicine.bin";
    private static final String ORDER_FILE = "MedicineOrder.bin";

    public static ObservableList<Medicine> stock() {
        return GenericFileManager.readAll(Medicine.class, STOCK_FILE);
    }

    // Medicines patients can order: in stock and not expired
    public static List<Medicine> available() {
        return stock().stream().filter(m -> m.getQuantity() > 0 && m.getExpiryDate().isAfter(LocalDate.now())).toList();
    }

    // Adds a new medicine or updates the one with this name
    public static void updateStock(String name, int quantity, LocalDate expiryDate) {
        ObservableList<Medicine> stock = stock();
        Medicine medicine = find(stock, name);
        if (medicine == null) {
            stock.add(new Medicine(name, quantity, 10, expiryDate)); // the price can be changed on Update Price
        } else {
            medicine.setQuantity(quantity);
            medicine.setExpiryDate(expiryDate);
        }
        GenericFileManager.writeAll(stock, STOCK_FILE);
    }

    // Returns false when there is no medicine with this name
    public static boolean updatePrice(String name, double price) {
        ObservableList<Medicine> stock = stock();
        Medicine medicine = find(stock, name);
        if (medicine == null) return false;
        medicine.setPrice(price);
        GenericFileManager.writeAll(stock, STOCK_FILE);
        return true;
    }

    // Takes the medicine out of the stock, saves the order and bills the patient
    public static Bill order(Patient patient, String name, int quantity, String address, String phone) {
        ObservableList<Medicine> stock = stock();
        Medicine medicine = find(stock, name);
        if (medicine == null || quantity < 1 || medicine.getQuantity() < quantity) {
            throw new IllegalArgumentException("We only have " + (medicine == null ? 0 : medicine.getQuantity()) + " of this medicine");
        }
        medicine.setQuantity(medicine.getQuantity() - quantity);
        GenericFileManager.writeAll(stock, STOCK_FILE);

        ObservableList<MedicineOrder> orders = orders();
        int id = orders.stream().mapToInt(MedicineOrder::getId).max().orElse(0) + 1;
        orders.add(new MedicineOrder(id, patient, medicine.getName(), quantity, address, phone));
        GenericFileManager.writeAll(orders, ORDER_FILE);
        return Bills.add(patient, Bill.MEDICINE, quantity + " x " + medicine.getName(), quantity * medicine.getPrice());
    }

    public static ObservableList<MedicineOrder> orders() {
        return GenericFileManager.readAll(MedicineOrder.class, ORDER_FILE);
    }

    public static void markDelivered(int orderId) {
        ObservableList<MedicineOrder> orders = orders();
        orders.stream().filter(o -> o.getId() == orderId).forEach(o -> o.setStatus("Delivered"));
        GenericFileManager.writeAll(orders, ORDER_FILE);
    }

    private static Medicine find(List<Medicine> stock, String name) {
        return stock.stream().filter(m -> m.getName().equalsIgnoreCase(name.trim())).findFirst().orElse(null);
    }
}
