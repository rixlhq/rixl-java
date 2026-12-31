package com.rixl.sdk.organizations.item.apikeys.v1.item.rotate;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * An empty body replaces the secret immediately and every earlier secret stops working. overlap_seconds stages the rotation instead: the current secret keeps working until the deadline, and staging again while an overlap is active fails. replace_pending reissues the new secret during an active overlap without moving or extending the previous secret&apos;s deadline.rotate_api_key.single_mode // overlap_seconds and replace_pending are mutually exclusive
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RotatePostRequestBody implements Parsable {
    /**
     * Stage the rotation: keep the current secret working for this many seconds (300 to 604800). Rejected while an overlap is already active. Omit to replace the secret immediately.
     */
    private Integer overlapSeconds;
    /**
     * During an active overlap, replace the new secret with a fresh one. The previous secret and its deadline are unchanged.
     */
    private Boolean replacePending;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RotatePostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static RotatePostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RotatePostRequestBody();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("overlap_seconds", (n) -> { this.setOverlapSeconds(n.getIntegerValue()); });
        deserializerMap.put("replace_pending", (n) -> { this.setReplacePending(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the overlap_seconds property value. Stage the rotation: keep the current secret working for this many seconds (300 to 604800). Rejected while an overlap is already active. Omit to replace the secret immediately.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getOverlapSeconds() {
        return this.overlapSeconds;
    }
    /**
     * Gets the replace_pending property value. During an active overlap, replace the new secret with a fresh one. The previous secret and its deadline are unchanged.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getReplacePending() {
        return this.replacePending;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("overlap_seconds", this.getOverlapSeconds());
        writer.writeBooleanValue("replace_pending", this.getReplacePending());
    }
    /**
     * Sets the overlap_seconds property value. Stage the rotation: keep the current secret working for this many seconds (300 to 604800). Rejected while an overlap is already active. Omit to replace the secret immediately.
     * @param value Value to set for the overlap_seconds property.
     */
    public void setOverlapSeconds(@jakarta.annotation.Nullable final Integer value) {
        this.overlapSeconds = value;
    }
    /**
     * Sets the replace_pending property value. During an active overlap, replace the new secret with a fresh one. The previous secret and its deadline are unchanged.
     * @param value Value to set for the replace_pending property.
     */
    public void setReplacePending(@jakarta.annotation.Nullable final Boolean value) {
        this.replacePending = value;
    }
}
