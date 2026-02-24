package com.iot.repository;

import com.iot.model.Measurement;
import org.springframework.stereotype.Repository;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class MeasurementRepository {
    private final List<Measurement> measurements = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    @PostConstruct
    public void init() {
        Measurement m1 = new Measurement();
        m1.setId(idGenerator.getAndIncrement());
        m1.setDeviceId(1);
        m1.setTimestamp(1000);
        m1.setValor(25.5);
        measurements.add(m1);

        Measurement m2 = new Measurement();
        m2.setId(idGenerator.getAndIncrement());
        m2.setDeviceId(1);
        m2.setTimestamp(2000);
        m2.setValor(26.0);
        measurements.add(m2);
    }

    public List<Measurement> findAll() {
        return new ArrayList<>(measurements);
    }

    public List<Measurement> findByDeviceId(Integer deviceId) {
        List<Measurement> result = new ArrayList<>();
        for (Measurement m : measurements) {
            if (m.getDeviceId() != null && m.getDeviceId().equals(deviceId)) {
                result.add(m);
            }
        }
        return result;
    }

    public void save(Measurement m) {
        if (m.getId() == null) {
            m.setId(idGenerator.getAndIncrement());
        }
        measurements.add(m);
    }
}
