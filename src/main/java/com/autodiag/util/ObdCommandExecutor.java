package com.autodiag.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class ObdCommandExecutor {

    private boolean isConnected = false;
    private String currentPort = null;

    public void connect(String portName) throws Exception {
        log.info("Connecting to OBD-II adapter on port: {}", portName);
        // Имитация подключения
        if (portName == null || portName.isEmpty()) {
            throw new Exception("Invalid port name");
        }
        isConnected = true;
        currentPort = portName;
        log.info("Connected successfully");
    }

    public List<String> getTroubleCodes() throws Exception {
        if (!isConnected) {
            throw new Exception("Not connected to OBD-II adapter");
        }

        log.info("Reading trouble codes...");
        // Имитация чтения кодов ошибок
        List<String> codes = new ArrayList<>();
        codes.add("P0301");
        codes.add("P0420");
        return codes;
    }

    public void clearTroubleCodes() throws Exception {
        if (!isConnected) {
            throw new Exception("Not connected to OBD-II adapter");
        }

        log.info("Clearing trouble codes...");
        // Имитация очистки кодов ошибок
        Thread.sleep(500);
        log.info("Trouble codes cleared");
    }

    public Map<String, Object> getLiveParameters() throws Exception {
        if (!isConnected) {
            throw new Exception("Not connected to OBD-II adapter");
        }

        log.info("Reading live parameters...");
        Map<String, Object> data = new HashMap<>();
        data.put("rpm", 750);
        data.put("speed", 0);
        data.put("coolantTemp", 90);
        data.put("fuelLevel", 65);
        data.put("engineLoad", 5);
        data.put("intakeTemp", 25);
        data.put("throttlePosition", 0);
        return data;
    }

    public void disconnect() {
        if (isConnected) {
            log.info("Disconnecting from OBD-II adapter on port: {}", currentPort);
            isConnected = false;
            currentPort = null;
        }
    }
}