package com.KendryGuerrero.Real_Time_Messaging;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

public class ModularityTests {
    private final ApplicationModules modules = ApplicationModules.of(RealTimeMessagingApplication.class);

    @Test
    void verifyModulesStructure(){
        modules.verify();


    }
    @Test
    void printModules(){
        modules.forEach(System.out::println);
    }
}
