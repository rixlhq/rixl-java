package com.rixl.sdk.models.apikeys.v1;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Whether only the current secret is valid, or the previous secret is also valid until previous_secret_expires_at.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SecretState implements ValuedEnum {
    SECRET_STATE_UNSPECIFIED("SECRET_STATE_UNSPECIFIED"),
    SECRET_STATE_SINGLE("SECRET_STATE_SINGLE"),
    SECRET_STATE_OVERLAP("SECRET_STATE_OVERLAP");
    public final String value;
    SecretState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SecretState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "SECRET_STATE_UNSPECIFIED": return SECRET_STATE_UNSPECIFIED;
            case "SECRET_STATE_SINGLE": return SECRET_STATE_SINGLE;
            case "SECRET_STATE_OVERLAP": return SECRET_STATE_OVERLAP;
            default: return null;
        }
    }
}
