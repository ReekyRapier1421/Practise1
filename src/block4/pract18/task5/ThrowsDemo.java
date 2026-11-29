package block4.pract18.task5;

public class ThrowsDemo {
    public void getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            System.out.println("data for " + key);
        } catch (NullPointerException e) {
            // Обработка внутри метода скрывает ошибку от вызывающего кода.
            System.out.println(e);
        }
    }
}
