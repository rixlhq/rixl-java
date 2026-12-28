package com.rixl.sdk.models.images.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ImageDelivery implements Parsable {
    /**
     * Ascending by width. The last candidate is the full-size image.
     */
    private java.util.List<ImageVariant> variants;
    /**
     * Changes whenever the image or poster is replaced.
     */
    private String version;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ImageDelivery}
     */
    @jakarta.annotation.Nonnull
    public static ImageDelivery createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ImageDelivery();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("variants", (n) -> { this.setVariants(n.getCollectionOfObjectValues(ImageVariant::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the variants property value. Ascending by width. The last candidate is the full-size image.
     * @return a {@link java.util.List<ImageVariant>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ImageVariant> getVariants() {
        return this.variants;
    }
    /**
     * Gets the version property value. Changes whenever the image or poster is replaced.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVersion() {
        return this.version;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("variants", this.getVariants());
        writer.writeStringValue("version", this.getVersion());
    }
    /**
     * Sets the variants property value. Ascending by width. The last candidate is the full-size image.
     * @param value Value to set for the variants property.
     */
    public void setVariants(@jakarta.annotation.Nullable final java.util.List<ImageVariant> value) {
        this.variants = value;
    }
    /**
     * Sets the version property value. Changes whenever the image or poster is replaced.
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final String value) {
        this.version = value;
    }
}
