package com.app.ecom.Activity;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("laptop")
public class Laptop implements Computer {
     public String show() {
         return "It's a Laptop";
     }
}
