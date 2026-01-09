Поскольку код для lombok и mapstruct генерируются во время компиляции, то надо их работу согласовать, добавив:

```
<path>
  <groupId>org.projectlombok</groupId>
  <artifactId>lombok-mapstruct-binding</artifactId>
  <version>0.2.0</version>
</path>
```
- Теперь сначала генерится lombok
- Затем генерится mapstruct

Смотреть в порядке:
1) package edu.sandbox.mappers.SimpleSourceDestinationMapper
2) package edu.sandbox.mappers.AbstractMapper
3) package edu.sandbox.mappers.EmployeeDtoMapper
4) package edu.sandbox.mappers.TransactionMapper
5) package edu.sandbox.mappers.CarsMapper