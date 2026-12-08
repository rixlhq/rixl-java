package com.rixl.sdk.models.project.v1;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomDomainState implements ValuedEnum {
    CUSTOM_DOMAIN_STATE_UNSPECIFIED("CUSTOM_DOMAIN_STATE_UNSPECIFIED"),
    CUSTOM_DOMAIN_STATE_PENDING("CUSTOM_DOMAIN_STATE_PENDING"),
    CUSTOM_DOMAIN_STATE_VERIFYING("CUSTOM_DOMAIN_STATE_VERIFYING"),
    CUSTOM_DOMAIN_STATE_ACTIVE("CUSTOM_DOMAIN_STATE_ACTIVE"),
    CUSTOM_DOMAIN_STATE_FAILED("CUSTOM_DOMAIN_STATE_FAILED");
    public final String value;
    CustomDomainState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomDomainState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CUSTOM_DOMAIN_STATE_UNSPECIFIED": return CUSTOM_DOMAIN_STATE_UNSPECIFIED;
            case "CUSTOM_DOMAIN_STATE_PENDING": return CUSTOM_DOMAIN_STATE_PENDING;
            case "CUSTOM_DOMAIN_STATE_VERIFYING": return CUSTOM_DOMAIN_STATE_VERIFYING;
            case "CUSTOM_DOMAIN_STATE_ACTIVE": return CUSTOM_DOMAIN_STATE_ACTIVE;
            case "CUSTOM_DOMAIN_STATE_FAILED": return CUSTOM_DOMAIN_STATE_FAILED;
            default: return null;
        }
    }
}
