package com.alok.razorpay.merchant.mapper;

import com.alok.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.alok.razorpay.merchant.dto.response.MerchantResponse;
import com.alok.razorpay.merchant.entity.Merchant;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MerchantMapper {

    Merchant toEntityFromSignUpRequest(MerchantSignupRequest request);

    @Mapping(source = "status", target = "merchantStatus")
    MerchantResponse toResponse(Merchant merchant);
}