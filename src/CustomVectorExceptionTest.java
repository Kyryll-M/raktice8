public class CustomVectorExceptionTest {

    public static void main(String[] args) {
        System.out.println("=== Тестування власних виключень CustomVector ===\n");

        // ========== ТЕСТ 1: InvalidCapacityException (Checked) ==========
        System.out.println("1. Тестування InvalidCapacityException:");

        System.out.print("   Спроба створити вектор з від'ємною ємністю -5: ");
        try {
            CustomVector vector1 = new CustomVector(-5);
        } catch (InvalidCapacityException e) {
            System.out.println("✓ Перехоплено checked exception: " + e.getMessage());
        }

        System.out.print("   Спроба створити вектор з ємністю 150 (більше MAX=100): ");
        try {
            CustomVector vector2 = new CustomVector(150);
        } catch (InvalidCapacityException e) {
            System.out.println("✓ Перехоплено checked exception: " + e.getMessage());
        }
        System.out.println();

        // ========== ТЕСТ 2: Створення вектора з коректною ємністю ==========
        System.out.println("2. Створення вектора з коректною ємністю:");
        CustomVector vector = null;
        try {
            vector = new CustomVector(5);
            System.out.println("   ✓ Вектор створено. Ємність: " + vector.capacity());
        } catch (InvalidCapacityException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();

        // ========== ТЕСТ 3: VectorFullException (Checked) ==========
        System.out.println("3. Тестування VectorFullException:");
        try {
            for (int i = 1; i <= 110; i++) {
                vector.add("Елемент " + i);
                if (i <= 10 || i == 50 || i == 100) {
                    System.out.println("   Додано елемент " + i + ", розмір: " + vector.size() +
                            ", ємність: " + vector.capacity());
                }
            }
        } catch (VectorFullException e) {
            System.out.println("   ✓ Перехоплено checked exception: " + e.getMessage());
            System.out.println("   Останній розмір перед помилкою: " + vector.size());
        }
        System.out.println();

        // ========== ТЕСТ 4: VectorIndexOutOfBoundsException (Unchecked) ==========
        System.out.println("4. Тестування VectorIndexOutOfBoundsException:");
        try {
            System.out.print("   Спроба отримати елемент за індексом 1000: ");
            Object element = vector.get(1000);
        } catch (VectorIndexOutOfBoundsException e) {
            System.out.println("✓ Перехоплено unchecked exception: " + e.getMessage());
        }

        try {
            System.out.print("   Спроба додати елемент за індексом -1: ");
            vector.add(-1, "Некоректний");
        } catch (VectorIndexOutOfBoundsException e) {
            System.out.println("✓ Перехоплено unchecked exception: " + e.getMessage());
        } catch (VectorFullException e) {
            System.out.println("   VectorFullException: " + e.getMessage());
        }
        System.out.println();

        // ========== ТЕСТ 5: VectorEmptyException (Unchecked) ==========
        System.out.println("5. Тестування VectorEmptyException:");
        CustomVector emptyVector = null;
        try {
            emptyVector = new CustomVector(10);
            System.out.println("   Створено порожній вектор");
        } catch (InvalidCapacityException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }

        try {
            System.out.print("   Спроба отримати перший елемент з порожнього вектора: ");
            emptyVector.getFirst();
        } catch (VectorEmptyException e) {
            System.out.println("✓ Перехоплено unchecked exception: " + e.getMessage());
        }

        try {
            System.out.print("   Спроба отримати останній елемент з порожнього вектора: ");
            emptyVector.getLast();
        } catch (VectorEmptyException e) {
            System.out.println("✓ Перехоплено unchecked exception: " + e.getMessage());
        }
        System.out.println();

        // ========== ТЕСТ 6: ElementNotFoundException (Checked) ==========
        System.out.println("6. Тестування ElementNotFoundException:");

        CustomVector testVector = null;
        try {
            testVector = new CustomVector(10);
            testVector.add("Яблуко");
            testVector.add("Банан");
            testVector.add("Вишня");
            System.out.println("   Вектор: " + testVector);
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Помилка створення: " + e.getMessage());
        }

        try {
            System.out.print("   Пошук елементу 'Банан': ");
            int index = testVector.indexOf("Банан");
            System.out.println("✓ Елемент знайдено за індексом: " + index);
        } catch (ElementNotFoundException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }

        try {
            System.out.print("   Пошук елементу 'Апельсин': ");
            int index = testVector.indexOf("Апельсин");
        } catch (ElementNotFoundException e) {
            System.out.println("✓ Перехоплено checked exception: " + e.getMessage());
        }
        System.out.println();

        // ========== ТЕСТ 7: Метод contains з внутрішньою обробкою ==========
        System.out.println("7. Тестування методу contains:");
        System.out.println("   Чи містить вектор 'Банан'? " + testVector.contains("Банан"));
        System.out.println("   Чи містить вектор 'Апельсин'? " + testVector.contains("Апельсин"));
        System.out.println();

        // ========== ТЕСТ 8: Обробка кількох виключень в одному блоці ==========
        System.out.println("8. Обробка кількох виключень:");

        try {
            CustomVector multiExceptionVector = new CustomVector(3);
            multiExceptionVector.add("A");
            multiExceptionVector.add("B");
            multiExceptionVector.add("C");
            multiExceptionVector.add("D");
        } catch (InvalidCapacityException e) {
            System.out.println("   InvalidCapacityException: " + e.getMessage());
        } catch (VectorFullException e) {
            System.out.println("   ✓ VectorFullException: " + e.getMessage());
        }

        try {
            CustomVector multiExceptionVector2 = new CustomVector(-10);
        } catch (InvalidCapacityException e) {
            System.out.println("   ✓ InvalidCapacityException: " + e.getMessage());
        }

        System.out.println();

        // ========== ТЕСТ 9: finally блок ==========
        System.out.println("9. Демонстрація finally блоку:");
        try {
            CustomVector finallyVector = new CustomVector(5);
            finallyVector.add("Тест");
            System.out.println("   Операція виконана успішно");
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Виняток: " + e.getMessage());
        } finally {
            System.out.println("   ✓ finally блок виконано (завжди)");
        }

        try {
            CustomVector finallyVector2 = new CustomVector(-5);
        } catch (InvalidCapacityException e) {
            System.out.println("   Виняток: " + e.getMessage());
        } finally {
            System.out.println("   ✓ finally блок виконано навіть при винятку");
        }
        System.out.println();

        // ========== ТЕСТ 10: Різні сценарії використання ==========
        System.out.println("10. Різні сценарії використання:");

        CustomVector demoVector = null;
        try {
            demoVector = new CustomVector(20);
            for (int i = 1; i <= 15; i++) {
                demoVector.add("Елемент " + i);
            }
            System.out.println("   Вектор заповнено. Розмір: " + demoVector.size());
            System.out.println("   Перший елемент: " + demoVector.getFirst());
            System.out.println("   Останній елемент: " + demoVector.getLast());
            System.out.println("   Елемент за індексом 5: " + demoVector.get(5));

            demoVector.remove(5);
            System.out.println("   Після видалення індексу 5, розмір: " + demoVector.size());

            demoVector.set(0, "Новий перший");
            System.out.println("   Після заміни першого елементу: " + demoVector.getFirst());

            demoVector.clear();
            System.out.println("   Після очищення, розмір: " + demoVector.size());
            System.out.println("   Чи порожній? " + demoVector.isEmpty());

        } catch (InvalidCapacityException e) {
            System.out.println("   Помилка створення: " + e.getMessage());
        } catch (VectorFullException e) {
            System.out.println("   Помилка додавання: " + e.getMessage());
        } catch (VectorIndexOutOfBoundsException | VectorEmptyException e) {
            System.out.println("   Помилка доступу: " + e.getMessage());
        }

        System.out.println("\n=== Тестування завершено ===");
    }
}