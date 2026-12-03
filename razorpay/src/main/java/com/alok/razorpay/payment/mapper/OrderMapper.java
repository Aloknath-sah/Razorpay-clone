package com.alok.razorpay.payment.mapper;

import com.alok.razorpay.payment.dto.response.OrderResponse;
import com.alok.razorpay.payment.entity.OrderRecord;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {

    OrderResponse toResponse(OrderRecord orderRecord);
}
