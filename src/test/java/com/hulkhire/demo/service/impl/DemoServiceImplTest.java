package com.hulkhire.demo.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationContext;

import lombok.extern.slf4j.Slf4j;
@Slf4j 
@ExtendWith(MockitoExtension.class)
public class DemoServiceImplTest {
    @Mock 
    private ApplicationContext applicationContext;
    @InjectMocks  
    private DemoServiceImpl demoServiceImpl;
    @Test
    void testProcess() {
    //     log.info("===========>testProcess called for DemoServiceImplTest");
    //     //arrange for the funtional class
    //     Random random = new Random();
    //     when(applicationContext.getBean("createRandom1", Random.class)).thenReturn(random);

    //     //act as funtional class
    //     demoServiceImpl.process();

    //     //assert for the funtional class
    //     assertNotNull(random);
    // }
}
}
