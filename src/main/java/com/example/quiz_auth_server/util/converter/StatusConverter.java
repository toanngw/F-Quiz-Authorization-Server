package com.example.quiz_auth_server.util.converter;

import com.example.quiz_auth_server.util.enums.Status;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class StatusConverter implements AttributeConverter<Status, String> {

    @Override
    public String convertToDatabaseColumn(Status status) {
        if (status == null) {
            return null;
        }
        return status.getValue(); // Store "active" instead of "ACTIVE"
    }

    @Override
    public Status convertToEntityAttribute(String dbValue) {
        if (dbValue == null) {
            return null;
        }
        return Status.fromValue(dbValue); // Convert "active" → Status.ACTIVE
    }
}

