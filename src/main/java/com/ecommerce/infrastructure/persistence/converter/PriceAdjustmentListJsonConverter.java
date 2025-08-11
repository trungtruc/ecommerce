package com.ecommerce.infrastructure.persistence.converter;

import com.ecommerce.domain.model.vo.PriceAdjustment;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Collections;
import java.util.List;

@Converter(autoApply = false)
public class PriceAdjustmentListJsonConverter implements AttributeConverter<List<PriceAdjustment>, String> {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    @Override
    public String convertToDatabaseColumn(List<PriceAdjustment> attribute) {
        try {
            return MAPPER.writeValueAsString(attribute == null ? Collections.emptyList() : attribute);
        } catch (Exception ex) {
            throw new IllegalStateException("Serialize List<PriceAdjustment> failed", ex);
        }
    }

    @Override
    public List<PriceAdjustment> convertToEntityAttribute(String dbData) {
        try {
            return dbData == null ? Collections.emptyList()
                    : MAPPER.readValue(dbData, new TypeReference<List<PriceAdjustment>>() {
            });
        } catch (Exception ex) {
            throw new IllegalStateException("Serialize PriceAdjustment list failed", ex);
        }
    }
}
