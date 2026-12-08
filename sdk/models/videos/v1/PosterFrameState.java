package com.rixl.sdk.models.videos.v1;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PosterFrameState implements ValuedEnum {
    POSTER_FRAME_STATE_UNSPECIFIED("POSTER_FRAME_STATE_UNSPECIFIED"),
    POSTER_FRAME_STATE_PENDING("POSTER_FRAME_STATE_PENDING"),
    POSTER_FRAME_STATE_RUNNING("POSTER_FRAME_STATE_RUNNING"),
    POSTER_FRAME_STATE_DONE("POSTER_FRAME_STATE_DONE"),
    POSTER_FRAME_STATE_FAILED("POSTER_FRAME_STATE_FAILED"),
    POSTER_FRAME_STATE_SUPERSEDED("POSTER_FRAME_STATE_SUPERSEDED");
    public final String value;
    PosterFrameState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PosterFrameState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "POSTER_FRAME_STATE_UNSPECIFIED": return POSTER_FRAME_STATE_UNSPECIFIED;
            case "POSTER_FRAME_STATE_PENDING": return POSTER_FRAME_STATE_PENDING;
            case "POSTER_FRAME_STATE_RUNNING": return POSTER_FRAME_STATE_RUNNING;
            case "POSTER_FRAME_STATE_DONE": return POSTER_FRAME_STATE_DONE;
            case "POSTER_FRAME_STATE_FAILED": return POSTER_FRAME_STATE_FAILED;
            case "POSTER_FRAME_STATE_SUPERSEDED": return POSTER_FRAME_STATE_SUPERSEDED;
            default: return null;
        }
    }
}
