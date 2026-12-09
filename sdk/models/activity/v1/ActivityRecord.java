package com.rixl.sdk.models.activity.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.rixl.sdk.models.google.protobuf.Struct;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ActivityRecord implements Parsable {
    /**
     * The action property
     */
    private String action;
    /**
     * The actor_id property
     */
    private String actorId;
    /**
     * The actor_label property
     */
    private String actorLabel;
    /**
     * The actor_type property
     */
    private String actorType;
    /**
     * The client_ip property
     */
    private String clientIp;
    /**
     * The error_code property
     */
    private String errorCode;
    /**
     * The id property
     */
    private String id;
    /**
     * A JSON object whose property values may be any JSON value.
     */
    private Struct metadata;
    /**
     * A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     */
    private OffsetDateTime occurredAt;
    /**
     * The outcome property
     */
    private String outcome;
    /**
     * The project_id property
     */
    private String projectId;
    /**
     * The request_id property
     */
    private String requestId;
    /**
     * The resource_id property
     */
    private String resourceId;
    /**
     * The resource_type property
     */
    private String resourceType;
    /**
     * The user_agent property
     */
    private String userAgent;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ActivityRecord}
     */
    @jakarta.annotation.Nonnull
    public static ActivityRecord createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ActivityRecord();
    }
    /**
     * Gets the action property value. The action property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAction() {
        return this.action;
    }
    /**
     * Gets the actor_id property value. The actor_id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorId() {
        return this.actorId;
    }
    /**
     * Gets the actor_label property value. The actor_label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorLabel() {
        return this.actorLabel;
    }
    /**
     * Gets the actor_type property value. The actor_type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorType() {
        return this.actorType;
    }
    /**
     * Gets the client_ip property value. The client_ip property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getClientIp() {
        return this.clientIp;
    }
    /**
     * Gets the error_code property value. The error_code property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getErrorCode() {
        return this.errorCode;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(15);
        deserializerMap.put("action", (n) -> { this.setAction(n.getStringValue()); });
        deserializerMap.put("actor_id", (n) -> { this.setActorId(n.getStringValue()); });
        deserializerMap.put("actor_label", (n) -> { this.setActorLabel(n.getStringValue()); });
        deserializerMap.put("actor_type", (n) -> { this.setActorType(n.getStringValue()); });
        deserializerMap.put("client_ip", (n) -> { this.setClientIp(n.getStringValue()); });
        deserializerMap.put("error_code", (n) -> { this.setErrorCode(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(Struct::createFromDiscriminatorValue)); });
        deserializerMap.put("occurred_at", (n) -> { this.setOccurredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("outcome", (n) -> { this.setOutcome(n.getStringValue()); });
        deserializerMap.put("project_id", (n) -> { this.setProjectId(n.getStringValue()); });
        deserializerMap.put("request_id", (n) -> { this.setRequestId(n.getStringValue()); });
        deserializerMap.put("resource_id", (n) -> { this.setResourceId(n.getStringValue()); });
        deserializerMap.put("resource_type", (n) -> { this.setResourceType(n.getStringValue()); });
        deserializerMap.put("user_agent", (n) -> { this.setUserAgent(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the metadata property value. A JSON object whose property values may be any JSON value.
     * @return a {@link Struct}
     */
    @jakarta.annotation.Nullable
    public Struct getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the occurred_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getOccurredAt() {
        return this.occurredAt;
    }
    /**
     * Gets the outcome property value. The outcome property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOutcome() {
        return this.outcome;
    }
    /**
     * Gets the project_id property value. The project_id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProjectId() {
        return this.projectId;
    }
    /**
     * Gets the request_id property value. The request_id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRequestId() {
        return this.requestId;
    }
    /**
     * Gets the resource_id property value. The resource_id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getResourceId() {
        return this.resourceId;
    }
    /**
     * Gets the resource_type property value. The resource_type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getResourceType() {
        return this.resourceType;
    }
    /**
     * Gets the user_agent property value. The user_agent property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUserAgent() {
        return this.userAgent;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("action", this.getAction());
        writer.writeStringValue("actor_id", this.getActorId());
        writer.writeStringValue("actor_label", this.getActorLabel());
        writer.writeStringValue("actor_type", this.getActorType());
        writer.writeStringValue("client_ip", this.getClientIp());
        writer.writeStringValue("error_code", this.getErrorCode());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeOffsetDateTimeValue("occurred_at", this.getOccurredAt());
        writer.writeStringValue("outcome", this.getOutcome());
        writer.writeStringValue("project_id", this.getProjectId());
        writer.writeStringValue("request_id", this.getRequestId());
        writer.writeStringValue("resource_id", this.getResourceId());
        writer.writeStringValue("resource_type", this.getResourceType());
        writer.writeStringValue("user_agent", this.getUserAgent());
    }
    /**
     * Sets the action property value. The action property
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final String value) {
        this.action = value;
    }
    /**
     * Sets the actor_id property value. The actor_id property
     * @param value Value to set for the actor_id property.
     */
    public void setActorId(@jakarta.annotation.Nullable final String value) {
        this.actorId = value;
    }
    /**
     * Sets the actor_label property value. The actor_label property
     * @param value Value to set for the actor_label property.
     */
    public void setActorLabel(@jakarta.annotation.Nullable final String value) {
        this.actorLabel = value;
    }
    /**
     * Sets the actor_type property value. The actor_type property
     * @param value Value to set for the actor_type property.
     */
    public void setActorType(@jakarta.annotation.Nullable final String value) {
        this.actorType = value;
    }
    /**
     * Sets the client_ip property value. The client_ip property
     * @param value Value to set for the client_ip property.
     */
    public void setClientIp(@jakarta.annotation.Nullable final String value) {
        this.clientIp = value;
    }
    /**
     * Sets the error_code property value. The error_code property
     * @param value Value to set for the error_code property.
     */
    public void setErrorCode(@jakarta.annotation.Nullable final String value) {
        this.errorCode = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. A JSON object whose property values may be any JSON value.
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Struct value) {
        this.metadata = value;
    }
    /**
     * Sets the occurred_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @param value Value to set for the occurred_at property.
     */
    public void setOccurredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.occurredAt = value;
    }
    /**
     * Sets the outcome property value. The outcome property
     * @param value Value to set for the outcome property.
     */
    public void setOutcome(@jakarta.annotation.Nullable final String value) {
        this.outcome = value;
    }
    /**
     * Sets the project_id property value. The project_id property
     * @param value Value to set for the project_id property.
     */
    public void setProjectId(@jakarta.annotation.Nullable final String value) {
        this.projectId = value;
    }
    /**
     * Sets the request_id property value. The request_id property
     * @param value Value to set for the request_id property.
     */
    public void setRequestId(@jakarta.annotation.Nullable final String value) {
        this.requestId = value;
    }
    /**
     * Sets the resource_id property value. The resource_id property
     * @param value Value to set for the resource_id property.
     */
    public void setResourceId(@jakarta.annotation.Nullable final String value) {
        this.resourceId = value;
    }
    /**
     * Sets the resource_type property value. The resource_type property
     * @param value Value to set for the resource_type property.
     */
    public void setResourceType(@jakarta.annotation.Nullable final String value) {
        this.resourceType = value;
    }
    /**
     * Sets the user_agent property value. The user_agent property
     * @param value Value to set for the user_agent property.
     */
    public void setUserAgent(@jakarta.annotation.Nullable final String value) {
        this.userAgent = value;
    }
}
