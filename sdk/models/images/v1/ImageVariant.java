package com.rixl.sdk.models.images.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ImageVariant implements Parsable {
    /**
     * False while the URL generates the variant on first request.
     */
    private Boolean generated;
    /**
     * The height property
     */
    private Integer height;
    /**
     * Longest-edge preset, 0 for the full-size image.
     */
    private Integer preset;
    /**
     * Encoded bytes, set once generated.
     */
    private String size;
    /**
     * The url property
     */
    private String url;
    /**
     * Encoded width in pixels.
     */
    private Integer width;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ImageVariant}
     */
    @jakarta.annotation.Nonnull
    public static ImageVariant createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ImageVariant();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("generated", (n) -> { this.setGenerated(n.getBooleanValue()); });
        deserializerMap.put("height", (n) -> { this.setHeight(n.getIntegerValue()); });
        deserializerMap.put("preset", (n) -> { this.setPreset(n.getIntegerValue()); });
        deserializerMap.put("size", (n) -> { this.setSize(n.getStringValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("width", (n) -> { this.setWidth(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the generated property value. False while the URL generates the variant on first request.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getGenerated() {
        return this.generated;
    }
    /**
     * Gets the height property value. The height property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getHeight() {
        return this.height;
    }
    /**
     * Gets the preset property value. Longest-edge preset, 0 for the full-size image.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPreset() {
        return this.preset;
    }
    /**
     * Gets the size property value. Encoded bytes, set once generated.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSize() {
        return this.size;
    }
    /**
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Gets the width property value. Encoded width in pixels.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getWidth() {
        return this.width;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("generated", this.getGenerated());
        writer.writeIntegerValue("height", this.getHeight());
        writer.writeIntegerValue("preset", this.getPreset());
        writer.writeStringValue("size", this.getSize());
        writer.writeStringValue("url", this.getUrl());
        writer.writeIntegerValue("width", this.getWidth());
    }
    /**
     * Sets the generated property value. False while the URL generates the variant on first request.
     * @param value Value to set for the generated property.
     */
    public void setGenerated(@jakarta.annotation.Nullable final Boolean value) {
        this.generated = value;
    }
    /**
     * Sets the height property value. The height property
     * @param value Value to set for the height property.
     */
    public void setHeight(@jakarta.annotation.Nullable final Integer value) {
        this.height = value;
    }
    /**
     * Sets the preset property value. Longest-edge preset, 0 for the full-size image.
     * @param value Value to set for the preset property.
     */
    public void setPreset(@jakarta.annotation.Nullable final Integer value) {
        this.preset = value;
    }
    /**
     * Sets the size property value. Encoded bytes, set once generated.
     * @param value Value to set for the size property.
     */
    public void setSize(@jakarta.annotation.Nullable final String value) {
        this.size = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Sets the width property value. Encoded width in pixels.
     * @param value Value to set for the width property.
     */
    public void setWidth(@jakarta.annotation.Nullable final Integer value) {
        this.width = value;
    }
}
