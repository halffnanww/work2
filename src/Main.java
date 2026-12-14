public class Main {
    public static void main(String[] args) {
        Garage garage = new Garage();

        Car car1 = new Car("A123AA", "Toyota Camry", 2021, 42000, true);
        Car car2 = new Car("B456BB", "Kia Rio", 2018, 78000, false);
        Car car3 = new Car("C789CC", "Toyota Camry", 2023, 18000, true);
        Car car4 = new Car("D111DD", "Hyundai Solaris", 2020, 51000, true);
        Car car5 = new Car("E222EE", "Kia Rio", 2022, 30000, true);
        Car car6 = new Car("F333FF", "Skoda Octavia", 2019, 90000, false);

        garage.add(car1);
        garage.add(car2);
        garage.add(car3);
        garage.add(car4);
        garage.add(car5);
        garage.add(car6);

        System.out.println("Все автомобили:");
        garage.getAll().forEach(System.out::println);

        System.out.println("\nПоиск автомобиля B456BB:");
        System.out.println(garage.findByPlate("B456BB").orElse(null));

        System.out.println("\nСвободные автомобили новее 2020 года (по возрастанию пробега):");
        System.out.println(garage.availablePlatesNewerThan(2020));

        System.out.println("\nГруппировка по модели:");
        garage.groupByModel().forEach((model, cars) ->
                System.out.println(model + ": " + cars)
        );

        System.out.println("\nУдаление автомобиля B456BB:");
        System.out.println("Удалён: " + garage.remove("B456BB"));
        System.out.println("Осталось автомобилей: " + garage.getAll().size());

        // некорректные данные конструктора
        try {
            Car invalid = new Car("X000XX", "Lada", 1980, 1000, true);
            garage.add(invalid);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка при создании автомобиля: " + e.getMessage());
        }

        // повторное добавление того же госномера
        try {
            Car duplicate = new Car("A123AA", "Другая модель", 2022, 10000, true);
            garage.add(duplicate);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при добавлении дубликата: " + e.getMessage());
        }
    }
}
