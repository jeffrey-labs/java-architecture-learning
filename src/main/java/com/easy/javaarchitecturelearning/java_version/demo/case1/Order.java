package com.easy.javaarchitecturelearning.java_version.demo.case1;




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
