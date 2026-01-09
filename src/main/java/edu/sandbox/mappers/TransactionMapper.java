package edu.sandbox.mappers;

import edu.sandbox.demo0.Transaction;
import edu.sandbox.demo0.TransactionDTO;
import org.mapstruct.Mapper;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

// В этом примере мы создали класс, в котором определили как из Transaction перегнать в TransactionDTO, со своей логикой,
// а затем добавили возможность так делать с коллекциями
@Mapper(componentModel = "spring")
public abstract class TransactionMapper {

    protected TransactionDTO toTransactionDTO(Transaction transaction) {
        TransactionDTO transactionDTO = new TransactionDTO();

        transactionDTO.setUuid(transaction.getUuid());
        transactionDTO.setTotalInCents(
                transaction.getTotal().multiply(new BigDecimal("100")).longValue()
        );
        return transactionDTO;
    }

    public abstract List<TransactionDTO> toTransactionDTO(Collection<Transaction> transactions);

}

// AppTest.test_TransactionMapper()