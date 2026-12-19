package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;
import java.util.List;

@Service
public class CarService {

    private final List<Car> cars = List.of(
            new Car("UAZ Patriot", "C228BO-67", "Black"),
            new Car("Toyota Camry", "M322EM-69", "Pink"),
            new Car("BMW", "C014BO-88", "Yellow"),
            new Car("Bimmer", "C052AC-52", "Black"),
            new Car("UAZ Bukhanka", "C009YC-11", "Gray")

    );

    public List<Car> getCars(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Число не может быть отрицательным");
        }
        if (count >= cars.size()) {
            return cars;
        }
        return cars.subList(0, count);
    }
}
