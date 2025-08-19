package com.example.demo.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype")
//prototype -> Hashcode deosn't change reference remains the same, instance specific
//singleton -> Hashcode remains same throughout the life cycle of the application
public class ScopedService {

    private static final Logger logger = LoggerFactory.getLogger(ScopedService.class);

    public ScopedService() {
        System.out.println("ScopedService created: " + this);
    }

    public String getScopeInfo() {
        logger.info("[ScopedService] getScopedInfo Method Called");
        return "ScopedService instance: " + this;
    }
}

