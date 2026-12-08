package com.rixl.sdk.models.upload.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.rixl.sdk.models.google.rpc.Status;
import com.rixl.sdk.models.images.v1.ImageUpload;
import com.rixl.sdk.models.videos.v1.VideoUpload;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * At most one of `video`, `image`, `error` may be set.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BatchUploadResult implements Parsable {
    /**
     * The client_ref property
     */
    private String clientRef;
    /**
     * The Status type defines a logical error model suitable for gRPC and REST APIs.
     */
    private Status error;
    /**
     * The image property
     */
    private ImageUpload image;
    /**
     * The index property
     */
    private Integer index;
    /**
     * VideoUpload carries the upload URLs for a video and its poster. On renewal a URL is empty when that object has already been received.
     */
    private VideoUpload video;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BatchUploadResult}
     */
    @jakarta.annotation.Nonnull
    public static BatchUploadResult createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BatchUploadResult();
    }
    /**
     * Gets the client_ref property value. The client_ref property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getClientRef() {
        return this.clientRef;
    }
    /**
     * Gets the error property value. The Status type defines a logical error model suitable for gRPC and REST APIs.
     * @return a {@link Status}
     */
    @jakarta.annotation.Nullable
    public Status getError() {
        return this.error;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("client_ref", (n) -> { this.setClientRef(n.getStringValue()); });
        deserializerMap.put("error", (n) -> { this.setError(n.getObjectValue(Status::createFromDiscriminatorValue)); });
        deserializerMap.put("image", (n) -> { this.setImage(n.getObjectValue(ImageUpload::createFromDiscriminatorValue)); });
        deserializerMap.put("index", (n) -> { this.setIndex(n.getIntegerValue()); });
        deserializerMap.put("video", (n) -> { this.setVideo(n.getObjectValue(VideoUpload::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the image property value. The image property
     * @return a {@link ImageUpload}
     */
    @jakarta.annotation.Nullable
    public ImageUpload getImage() {
        return this.image;
    }
    /**
     * Gets the index property value. The index property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getIndex() {
        return this.index;
    }
    /**
     * Gets the video property value. VideoUpload carries the upload URLs for a video and its poster. On renewal a URL is empty when that object has already been received.
     * @return a {@link VideoUpload}
     */
    @jakarta.annotation.Nullable
    public VideoUpload getVideo() {
        return this.video;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("client_ref", this.getClientRef());
        writer.writeObjectValue("error", this.getError());
        writer.writeObjectValue("image", this.getImage());
        writer.writeIntegerValue("index", this.getIndex());
        writer.writeObjectValue("video", this.getVideo());
    }
    /**
     * Sets the client_ref property value. The client_ref property
     * @param value Value to set for the client_ref property.
     */
    public void setClientRef(@jakarta.annotation.Nullable final String value) {
        this.clientRef = value;
    }
    /**
     * Sets the error property value. The Status type defines a logical error model suitable for gRPC and REST APIs.
     * @param value Value to set for the error property.
     */
    public void setError(@jakarta.annotation.Nullable final Status value) {
        this.error = value;
    }
    /**
     * Sets the image property value. The image property
     * @param value Value to set for the image property.
     */
    public void setImage(@jakarta.annotation.Nullable final ImageUpload value) {
        this.image = value;
    }
    /**
     * Sets the index property value. The index property
     * @param value Value to set for the index property.
     */
    public void setIndex(@jakarta.annotation.Nullable final Integer value) {
        this.index = value;
    }
    /**
     * Sets the video property value. VideoUpload carries the upload URLs for a video and its poster. On renewal a URL is empty when that object has already been received.
     * @param value Value to set for the video property.
     */
    public void setVideo(@jakarta.annotation.Nullable final VideoUpload value) {
        this.video = value;
    }
}
