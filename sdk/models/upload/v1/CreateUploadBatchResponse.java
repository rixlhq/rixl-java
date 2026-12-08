package com.rixl.sdk.models.upload.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateUploadBatchResponse implements Parsable {
    /**
     * The failed property
     */
    private Integer failed;
    /**
     * One result per item, in request order.
     */
    private java.util.List<BatchUploadResult> results;
    /**
     * The succeeded property
     */
    private Integer succeeded;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateUploadBatchResponse}
     */
    @jakarta.annotation.Nonnull
    public static CreateUploadBatchResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateUploadBatchResponse();
    }
    /**
     * Gets the failed property value. The failed property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getFailed() {
        return this.failed;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("failed", (n) -> { this.setFailed(n.getIntegerValue()); });
        deserializerMap.put("results", (n) -> { this.setResults(n.getCollectionOfObjectValues(BatchUploadResult::createFromDiscriminatorValue)); });
        deserializerMap.put("succeeded", (n) -> { this.setSucceeded(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the results property value. One result per item, in request order.
     * @return a {@link java.util.List<BatchUploadResult>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<BatchUploadResult> getResults() {
        return this.results;
    }
    /**
     * Gets the succeeded property value. The succeeded property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSucceeded() {
        return this.succeeded;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("failed", this.getFailed());
        writer.writeCollectionOfObjectValues("results", this.getResults());
        writer.writeIntegerValue("succeeded", this.getSucceeded());
    }
    /**
     * Sets the failed property value. The failed property
     * @param value Value to set for the failed property.
     */
    public void setFailed(@jakarta.annotation.Nullable final Integer value) {
        this.failed = value;
    }
    /**
     * Sets the results property value. One result per item, in request order.
     * @param value Value to set for the results property.
     */
    public void setResults(@jakarta.annotation.Nullable final java.util.List<BatchUploadResult> value) {
        this.results = value;
    }
    /**
     * Sets the succeeded property value. The succeeded property
     * @param value Value to set for the succeeded property.
     */
    public void setSucceeded(@jakarta.annotation.Nullable final Integer value) {
        this.succeeded = value;
    }
}
