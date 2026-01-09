package edu.sandbox.demo0;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionDTO {
    private String uuid;
    private Long totalInCents;
}
