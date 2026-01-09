package edu.sandbox;


import edu.sandbox.demo0.*;
import edu.sandbox.mappers.AbstractMapper;
import edu.sandbox.mappers.EmployeeDtoMapper;
import edu.sandbox.mappers.SimpleSourceDestinationMapper;

import edu.sandbox.mappers.TransactionMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;


@SpringBootTest
public class AppTest {
    private static final String DATE_FORMAT = "dd-MM-yyyy HH:mm:ss";
    SimpleDateFormat format = new SimpleDateFormat(DATE_FORMAT);

    @Autowired
    private SimpleSourceDestinationMapper simpleSourceDestinationMapper;
    @Autowired
    private AbstractMapper abstractMapper;
    @Autowired
    private EmployeeDtoMapper employeeDtoMapper;
    @Autowired
    private TransactionMapper transactionMapper;

    @Test
    public void test_Source_To_Destination() {
        SimpleSource simpleSource = new SimpleSource();
        simpleSource.setName("имя_1");
        simpleSource.setDescription("описание_1");

        SimpleDestination destination = simpleSourceDestinationMapper.sourceToDestination(simpleSource);

        assertEquals(simpleSource.getName(), destination.getName());
        assertEquals(simpleSource.getDescription(), destination.getDescription());
    }

    @Test
    public void test_Destination_To_Source() {
        SimpleDestination destination = new SimpleDestination();
        destination.setName("DestinationName");
        destination.setDescription("DestinationDescription");

        SimpleSource source = simpleSourceDestinationMapper.destinationToSource(destination);

        assertEquals(destination.getName(), source.getName());
        assertEquals(destination.getDescription(), source.getDescription());
    }

    @Test
    public void test_AbstractMapper() {
        SimpleSource simpleSource = new SimpleSource();
        simpleSource.setName("имя_1");
        simpleSource.setDescription("описание_1");

        SimpleDestination destination = abstractMapper.sourceToDestination(simpleSource);

        assertEquals("Hello from SimpleService " + simpleSource.getName(), destination.getName());
        //assertEquals("Hello from AbstractMapper " + simpleSource.getName(), destination.getName());
        assertEquals(simpleSource.getDescription(), destination.getDescription());
    }


    @Test
    public void test_Mapping_with_names_pojo_date_1() throws ParseException {
        Employee entity = new Employee();
        entity.setStartDt(new Date());

        EmployeeDTO dto = employeeDtoMapper.employeeToEmployeeDTO(entity);

        assertEquals(format.parse(dto.getEmployeeStartDt()).toString(),
                entity.getStartDt().toString());
    }

    @Test
    public void test_Mapping_with_names_pojo_date_2() throws ParseException {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setEmployeeId(10);
        dto.setEmployeeName("EmployeeName");
        dto.setEmployeeStartDt("01-04-2016 01:00:00");
        dto.setDivision(new DivisionDTO(228, "Division1"));

        Employee entity = employeeDtoMapper.employeeDTOtoEmployee(dto);

        assertEquals(dto.getEmployeeId(), entity.getId());
        assertEquals(dto.getEmployeeName(), entity.getName());
        assertEquals(dto.getDivision().getId(), entity.getDivision().getId());
        assertEquals(dto.getDivision().getName(), entity.getDivision().getName());
        assertEquals(format.parse(dto.getEmployeeStartDt()).toString(),
                entity.getStartDt().toString());
    }

    @Test
    public void test_TransactionMapper() {
        Transaction transaction_1 = new Transaction();
        Transaction transaction_2 = new Transaction();
        Transaction transaction_3 = new Transaction();
        transaction_1.setTotal(new BigDecimal("100.11"));
        transaction_2.setTotal(new BigDecimal("100.12"));
        transaction_3.setTotal(new BigDecimal("100.13"));
        Set<Transaction> transactionSet = new HashSet<>(Arrays.asList(
                transaction_1, transaction_2, transaction_3
        ));

        List<TransactionDTO> transactionDTOList = transactionMapper.toTransactionDTO(transactionSet);

        assertEquals(transactionSet.size(), transactionDTOList.size());
    }
}
