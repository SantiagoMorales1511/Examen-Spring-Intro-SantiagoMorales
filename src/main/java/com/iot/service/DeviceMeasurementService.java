package com.iot.service;

import com.iot.model.Device;
import com.iot.model.Measurement;
import com.iot.repository.DeviceRepository;
import com.iot.repository.MeasurementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DeviceMeasurementService {

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private MeasurementRepository measurementRepository;

    public AddResult addMeasurement(Integer deviceId, long timestamp, double valor) {
        Device device = deviceRepository.findById(deviceId);
        if (device == null) {
            return AddResult.RANGE;
        }
        if (valor < device.getMinValue() || valor > device.getMaxValue()) {
            return AddResult.RANGE;
        }
        List<Measurement> byDevice = measurementRepository.findByDeviceId(deviceId);
        for (Measurement m : byDevice) {
            if (m.getTimestamp() == timestamp) {
                return AddResult.DUPLICATE_TIMESTAMP;
            }
        }
        if (!byDevice.isEmpty()) {
            Measurement last = byDevice.stream()
                    .max(Comparator.comparingLong(Measurement::getTimestamp))
                    .orElse(null);
            if (last != null) {
                long diff = timestamp - last.getTimestamp();
                long min = device.getSamplingPeriod() - device.getTimeTolerance();
                long max = device.getSamplingPeriod() + device.getTimeTolerance();
                if (diff < min || diff > max) {
                    return AddResult.TIME_TOLERANCE;
                }
            }
        }
        Measurement m = new Measurement();
        m.setDeviceId(deviceId);
        m.setTimestamp(timestamp);
        m.setValor(valor);
        measurementRepository.save(m);
        return AddResult.OK;
    }

    public List<Device> findAllDevices() {
        return deviceRepository.findAll();
    }

    public List<Measurement> findAllMeasurements() {
        return measurementRepository.findAll();
    }
}
