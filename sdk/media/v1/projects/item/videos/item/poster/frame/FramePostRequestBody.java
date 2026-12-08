package com.rixl.sdk.media.v1.projects.item.videos.item.poster.frame;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FramePostRequestBody implements Parsable {
    /**
     * double.finite = true
     */
    private Double timestampSeconds;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FramePostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static FramePostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FramePostRequestBody();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("timestamp_seconds", (n) -> { this.setTimestampSeconds(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the timestamp_seconds property value. double.finite = true
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTimestampSeconds() {
        return this.timestampSeconds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("timestamp_seconds", this.getTimestampSeconds());
    }
    /**
     * Sets the timestamp_seconds property value. double.finite = true
     * @param value Value to set for the timestamp_seconds property.
     */
    public void setTimestampSeconds(@jakarta.annotation.Nullable final Double value) {
        this.timestampSeconds = value;
    }
}
