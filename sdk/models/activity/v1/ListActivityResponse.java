package com.rixl.sdk.models.activity.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ListActivityResponse implements Parsable {
    /**
     * The next_page_token property
     */
    private String nextPageToken;
    /**
     * The records property
     */
    private java.util.List<ActivityRecord> records;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ListActivityResponse}
     */
    @jakarta.annotation.Nonnull
    public static ListActivityResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ListActivityResponse();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("next_page_token", (n) -> { this.setNextPageToken(n.getStringValue()); });
        deserializerMap.put("records", (n) -> { this.setRecords(n.getCollectionOfObjectValues(ActivityRecord::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the next_page_token property value. The next_page_token property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNextPageToken() {
        return this.nextPageToken;
    }
    /**
     * Gets the records property value. The records property
     * @return a {@link java.util.List<ActivityRecord>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ActivityRecord> getRecords() {
        return this.records;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("next_page_token", this.getNextPageToken());
        writer.writeCollectionOfObjectValues("records", this.getRecords());
    }
    /**
     * Sets the next_page_token property value. The next_page_token property
     * @param value Value to set for the next_page_token property.
     */
    public void setNextPageToken(@jakarta.annotation.Nullable final String value) {
        this.nextPageToken = value;
    }
    /**
     * Sets the records property value. The records property
     * @param value Value to set for the records property.
     */
    public void setRecords(@jakarta.annotation.Nullable final java.util.List<ActivityRecord> value) {
        this.records = value;
    }
}
