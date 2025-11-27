package com.easy.javaarchitecturelearning.case1;




import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Data
public class Order {
    String orderNo;
    List<String> items;
}
