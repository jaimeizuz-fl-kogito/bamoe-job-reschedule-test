package org.bamoe.test;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.HashMap;
import java.util.Map;

import org.jboss.logging.Logger;

@ApplicationScoped
public class DummyServiceTask {

    Logger logger = Logger.getLogger(DummyServiceTask.class);
    private Map<String, Integer> executionCount = new HashMap<String, Integer>();

    public String execute(String name) {
        logger.info("Hello, " + name);
        return name + " was greeted";
    }    
}
