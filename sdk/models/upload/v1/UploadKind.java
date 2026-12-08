package com.rixl.sdk.models.upload.v1;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UploadKind implements ValuedEnum {
    UPLOAD_KIND_UNSPECIFIED("UPLOAD_KIND_UNSPECIFIED"),
    UPLOAD_KIND_VIDEO("UPLOAD_KIND_VIDEO"),
    UPLOAD_KIND_IMAGE("UPLOAD_KIND_IMAGE");
    public final String value;
    UploadKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UploadKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "UPLOAD_KIND_UNSPECIFIED": return UPLOAD_KIND_UNSPECIFIED;
            case "UPLOAD_KIND_VIDEO": return UPLOAD_KIND_VIDEO;
            case "UPLOAD_KIND_IMAGE": return UPLOAD_KIND_IMAGE;
            default: return null;
        }
    }
}
