package edu.sandbox.mappers;

import edu.sandbox.demo0.SimpleDestination;
import edu.sandbox.demo0.SimpleSource;
import edu.sandbox.service.SimpleService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

// В случае, когда в мапинге нужно использовать каки-то bean, то можно создать abstract class
@Mapper(componentModel="spring")
public abstract class AbstractMapper {

    @Autowired
    // MapStruct не умеет работать с private
    protected SimpleService simpleService;

    // target = "name" — указывает целевое поле в SimpleDestination
    // expression = "java(...)" — позволяет выполнить произвольный Java-код:
    //
    // Берётся name из SimpleSource - source.getName()
    // Передаётся в SimpleService.enrichName() для обработки
    // Результат записывается в destination.name
    @Mapping(target = "name", expression = "java(simpleService.enrichName(source.getName()))")
    //@Mapping(target = "name", expression = "java(\"Hello from AbstractMapper\" + source.getName())")
    public abstract SimpleDestination sourceToDestination(SimpleSource source);
}

// AppTest.test_AbstractMapper