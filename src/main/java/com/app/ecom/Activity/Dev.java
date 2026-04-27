package com.app.ecom.Activity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {

//    @Autowired
//    @Qualifier("laptop")
//    Computer laptopComputer;
//
//    @Autowired
//    @Qualifier("desktop")
//    Computer desktopComputer;

    private final Computer laptop;
    private final Computer desktop;

    public Dev(
            @Qualifier("laptop") Computer laptop,
            @Qualifier("desktop") Computer desktop
    ) {
        this.laptop = laptop;
        this.desktop = desktop;

    }

    public String displayLaptop() {
        return laptop.show();
    }

    public String displayDesktop() {
        return desktop.show();
    }
}