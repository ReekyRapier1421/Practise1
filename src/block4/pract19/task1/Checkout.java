package block4.pract19.task1;

import java.util.Map;

public class Checkout {
    // Учебный справочник клиентов магазина.
    private final Map<String, String> clients = Map.of(
            "Иванов Иван Иванович", "500100732259",
            "Петров Пётр Петрович", "123456789047");

    public void placeOrder(String name, String inn) throws InvalidInnException {
        String expected = clients.get(name.strip());
        if (!inn.equals(expected)) {
            throw new InvalidInnException("ИНН не соответствует указанному клиенту");
        }
        System.out.println("Заказ оформлен");
    }
}
