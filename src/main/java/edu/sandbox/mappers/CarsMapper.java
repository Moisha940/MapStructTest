package edu.sandbox.mappers;

import edu.sandbox.demo1.*;
import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring")
public abstract class CarsMapper {

    // @BeforeMapping метод помеченный аннотацией будет применен прямо перед мапингом
    //
    // @MappingTarget - для того, чтобы заполнять уже созданный объект(CarDTO), а не делать новый
    // можно поэкспериментировать и посмотреть на сгенеренный код с аннотацией и без нее
    @BeforeMapping
    protected void enrichDTOWithFuelType(Car car, @MappingTarget CarDTO carDto) {
        if (car instanceof ElectricCar) {
            carDto.setFuelType(FuelType.ELECTRIC);
        }
        if (car instanceof BioDieselCar) {
            carDto.setFuelType(FuelType.BIO_DIESEL);
        }
    }

    // @AfterMapping - метод помеченный аннотацией будет применен сразу после мапинга
    @AfterMapping
    protected void convertNameToUpperCase(@MappingTarget CarDTO carDto) {
        carDto.setName(carDto.getName().toUpperCase());
    }

    public abstract CarDTO toCarDto(Car car);
}

// Лучше глянуть сгенеренные классы для лучшего понимания

/*
*  @Override
    public CarDTO toCarDto(Car car) {
        if ( car == null ) {
            return null;
        }

        CarDTO carDTO = new CarDTO();

        enrichDTOWithFuelType( car, carDTO ); //@BeforeMapping

        carDTO.setId( car.getId() ); // мапинг
        carDTO.setName( car.getName() ); // мапинг

        convertNameToUpperCase( carDTO ); //@AfterMapping

        return carDTO;
    }
*
* */

