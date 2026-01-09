package edu.sandbox.mappers;

import edu.sandbox.demo0.SimpleDestination;
import edu.sandbox.demo0.SimpleSource;
import org.mapstruct.Mapper;

// Для работы со spring и генерации beans надо добавить componentModel = "spring"
@Mapper(componentModel = "spring")
public interface SimpleSourceDestinationMapper {

    SimpleDestination sourceToDestination(SimpleSource source);

    SimpleSource destinationToSource(SimpleDestination destination);
}

// AppTest.test_Source_To_Destination
// AppTest.test_Destination_To_Source
