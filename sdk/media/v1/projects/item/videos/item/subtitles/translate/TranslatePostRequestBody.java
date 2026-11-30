package com.rixl.sdk.media.v1.projects.item.videos.item.subtitles.translate;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TranslatePostRequestBody implements Parsable {
    /**
     * The source_subtitle_id property
     */
    private String sourceSubtitleId;
    /**
     * The target_languages property
     */
    private java.util.List<String> targetLanguages;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TranslatePostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TranslatePostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TranslatePostRequestBody();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("source_subtitle_id", (n) -> { this.setSourceSubtitleId(n.getStringValue()); });
        deserializerMap.put("target_languages", (n) -> { this.setTargetLanguages(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the source_subtitle_id property value. The source_subtitle_id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceSubtitleId() {
        return this.sourceSubtitleId;
    }
    /**
     * Gets the target_languages property value. The target_languages property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTargetLanguages() {
        return this.targetLanguages;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("source_subtitle_id", this.getSourceSubtitleId());
        writer.writeCollectionOfPrimitiveValues("target_languages", this.getTargetLanguages());
    }
    /**
     * Sets the source_subtitle_id property value. The source_subtitle_id property
     * @param value Value to set for the source_subtitle_id property.
     */
    public void setSourceSubtitleId(@jakarta.annotation.Nullable final String value) {
        this.sourceSubtitleId = value;
    }
    /**
     * Sets the target_languages property value. The target_languages property
     * @param value Value to set for the target_languages property.
     */
    public void setTargetLanguages(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.targetLanguages = value;
    }
}
