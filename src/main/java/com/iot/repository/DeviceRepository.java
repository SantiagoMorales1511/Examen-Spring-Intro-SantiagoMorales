package com.iot.repository;

import com.iot.model.Device;
import org.springframework.stereotype.Repository;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class DeviceRepository {
    private final List<Device> devices = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    @PostConstruct
    public void init() {
        Device d = new Device();
        d.setId(1);
        d.setName("Temp_Reactor_Principal");
        d.setSerialNumber("TMP-AX34-7789");
        d.setType("sensor de temperatura");
        d.setMinValue(0);
        d.setMaxValue(100);
        d.setSamplingPeriod(1000);
        d.setTimeTolerance(50);
        d.setUnit("celsius");
        devices.add(d);
    }

    public List<Device> findAll() {
        return new ArrayList<>(devices);
    }

    public Device findById(Integer id) {
        for (Device d : devices) {
            if (d.getId().equals(id)) return d;
        }
        return null;
    }

    public void save(Device device) {
        if (device.getId() == null) {
            device.setId(idGenerator.getAndIncrement());
        }
        devices.add(device);
    }
}
