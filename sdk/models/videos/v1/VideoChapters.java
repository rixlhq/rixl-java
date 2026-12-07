package com.rixl.sdk.models.videos.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class VideoChapters implements Parsable {
    /**
     * The chapters property
     */
    private java.util.List<Chapter> chapters;
    /**
     * Revision of the chapter list. Send it back as expected_revision on the next edit to reject the edit if someone else changed the chapters first.
     */
    private String revision;
    /**
     * The video_id property
     */
    private String videoId;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link VideoChapters}
     */
    @jakarta.annotation.Nonnull
    public static VideoChapters createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new VideoChapters();
    }
    /**
     * Gets the chapters property value. The chapters property
     * @return a {@link java.util.List<Chapter>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Chapter> getChapters() {
        return this.chapters;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("chapters", (n) -> { this.setChapters(n.getCollectionOfObjectValues(Chapter::createFromDiscriminatorValue)); });
        deserializerMap.put("revision", (n) -> { this.setRevision(n.getStringValue()); });
        deserializerMap.put("video_id", (n) -> { this.setVideoId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the revision property value. Revision of the chapter list. Send it back as expected_revision on the next edit to reject the edit if someone else changed the chapters first.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRevision() {
        return this.revision;
    }
    /**
     * Gets the video_id property value. The video_id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVideoId() {
        return this.videoId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("chapters", this.getChapters());
        writer.writeStringValue("revision", this.getRevision());
        writer.writeStringValue("video_id", this.getVideoId());
    }
    /**
     * Sets the chapters property value. The chapters property
     * @param value Value to set for the chapters property.
     */
    public void setChapters(@jakarta.annotation.Nullable final java.util.List<Chapter> value) {
        this.chapters = value;
    }
    /**
     * Sets the revision property value. Revision of the chapter list. Send it back as expected_revision on the next edit to reject the edit if someone else changed the chapters first.
     * @param value Value to set for the revision property.
     */
    public void setRevision(@jakarta.annotation.Nullable final String value) {
        this.revision = value;
    }
    /**
     * Sets the video_id property value. The video_id property
     * @param value Value to set for the video_id property.
     */
    public void setVideoId(@jakarta.annotation.Nullable final String value) {
        this.videoId = value;
    }
}
