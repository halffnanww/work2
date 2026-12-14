import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Garage {
    private final Map<String, Car> cars = new HashMap<>();

    public void add(Car x) {
        if (x == null) {
            throw new IllegalArgumentException("Нельзя добавить пустой объект автомобиля");
        }
        if (cars.containsKey(x.getPlate())) {
            throw new IllegalArgumentException(
                    "Автомобиль с госномером " + x.getPlate() + " уже существует"
            );
        }
        cars.put(x.getPlate(), x);
    }

    public Optional<Car> findByPlate(String plate) {
        return Optional.ofNullable(cars.get(plate));
    }

    public boolean remove(String plate) {
        return cars.remove(plate) != null;
    }

    public List<Car> getAll() {
        return new ArrayList<>(cars.values());
    }

    public List<String> availablePlatesNewerThan(int year) {
        return cars.values().stream()
                .filter(Car::isAvailable)
                .filter(car -> car.getYear() > year)
                .sorted(Comparator.comparingInt(Car::getMileageKm))
                .map(Car::getPlate)
                .toList();
    }

    public Map<String, List<Car>> groupByModel() {
        return cars.values().stream()
                .collect(Collectors.groupingBy(Car::getModel));
    }
}
