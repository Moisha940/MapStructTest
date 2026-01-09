package edu.sandbox.mappers;

import edu.sandbox.demo0.Division;
import edu.sandbox.demo0.DivisionDTO;
import edu.sandbox.demo0.Employee;
import edu.sandbox.demo0.EmployeeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmployeeDtoMapper {


    /** Свойства  @Mapping
     target() - обязательный параметр, указывает целевое поле (куда маппить)
     source() - исходное поле (откуда брать значение)
     ignore() - если true, пропускает это поле при маппинге

     dateFormat() - формат для преобразования даты в строку и обратно
     numberFormat() - формат для чисел

     constant() - задает постоянное значение для поля
     expression() - выражение на языке SpEL для вычисления значения
     defaultValue() - значение по умолчанию, если источник null
     defaultExpression() - выражение на языке SpEL для вычисления значения, если источник null

     conditionExpression() - условие, когда применять маппинг
     dependsOn() - указывает зависимости от других полей

     nullValueCheckStrategy - когда проверять на null
     nullValuePropertyMappingStrategy - что делать с полем при null (игнорировать, сбрасывать в null)

     qualifiedBy() / qualifiedByName() - указывают кастомный метод преобразования
     resultType() - конкретный тип для преобразования (когда возможны несколько вариантов)
     */
    @Mapping(target="employeeId", source = "entity.id")
    @Mapping(target="employeeName", source = "entity.name")
    @Mapping(target="employeeStartDt", source = "entity.startDt",
            dateFormat = "dd-MM-yyyy HH:mm:ss")
    EmployeeDTO employeeToEmployeeDTO(Employee entity);

    @Mapping(target="id", source="dto.employeeId")
    @Mapping(target="name", source="dto.employeeName")
    @Mapping(target="startDt", source="dto.employeeStartDt",
            dateFormat="dd-MM-yyyy HH:mm:ss")
    Employee employeeDTOtoEmployee(EmployeeDTO dto);


    // Это вспомогательные методы, которые мапят Division в DivisionDTO.
    // Эти классы являются полями в Employee и EmployeeDTo
    // (сработало и без них, кек)
    DivisionDTO divisionToDivisionDTO(Division entity);
    Division divisionDTOtoDivision(DivisionDTO dto);

}

// AppTest.test_Mapping_with_names_pojo_date_1
// AppTest.test_Mapping_with_names_pojo_date_2