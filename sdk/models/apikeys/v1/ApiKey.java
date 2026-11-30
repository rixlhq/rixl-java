package com.rixl.sdk.models.apikeys.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiKey implements Parsable {
    /**
     * A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     */
    private OffsetDateTime createdAt;
    /**
     * A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     */
    private OffsetDateTime expiringAt;
    /**
     * The id property
     */
    private String id;
    /**
     * A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     */
    private OffsetDateTime lastUsed;
    /**
     * The name property
     */
    private String name;
    /**
     * The org_id property
     */
    private String orgId;
    /**
     * The permissions property
     */
    private java.util.List<String> permissions;
    /**
     * The policy_ids property
     */
    private java.util.List<String> policyIds;
    /**
     * When the previous secret stops working. Unset unless a staged rotation overlap is active.
     */
    private OffsetDateTime previousSecretExpiresAt;
    /**
     * The project_id property
     */
    private String projectId;
    /**
     * The project_name property
     */
    private String projectName;
    /**
     * The secret property
     */
    private String secret;
    /**
     * When the current secret was issued by a rotation. Unset if the key was never rotated.
     */
    private OffsetDateTime secretRotatedAt;
    /**
     * Whether only the current secret is valid, or the previous secret is also valid until previous_secret_expires_at.
     */
    private SecretState secretState;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiKey}
     */
    @jakarta.annotation.Nonnull
    public static ApiKey createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiKey();
    }
    /**
     * Gets the created_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the expiring_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiringAt() {
        return this.expiringAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("created_at", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("expiring_at", (n) -> { this.setExpiringAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("last_used", (n) -> { this.setLastUsed(n.getOffsetDateTimeValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("org_id", (n) -> { this.setOrgId(n.getStringValue()); });
        deserializerMap.put("permissions", (n) -> { this.setPermissions(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("policy_ids", (n) -> { this.setPolicyIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("previous_secret_expires_at", (n) -> { this.setPreviousSecretExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("project_id", (n) -> { this.setProjectId(n.getStringValue()); });
        deserializerMap.put("project_name", (n) -> { this.setProjectName(n.getStringValue()); });
        deserializerMap.put("secret", (n) -> { this.setSecret(n.getStringValue()); });
        deserializerMap.put("secret_rotated_at", (n) -> { this.setSecretRotatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("secret_state", (n) -> { this.setSecretState(n.getEnumValue(SecretState::forValue)); });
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
     * Gets the last_used property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastUsed() {
        return this.lastUsed;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the org_id property value. The org_id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrgId() {
        return this.orgId;
    }
    /**
     * Gets the permissions property value. The permissions property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getPermissions() {
        return this.permissions;
    }
    /**
     * Gets the policy_ids property value. The policy_ids property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getPolicyIds() {
        return this.policyIds;
    }
    /**
     * Gets the previous_secret_expires_at property value. When the previous secret stops working. Unset unless a staged rotation overlap is active.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPreviousSecretExpiresAt() {
        return this.previousSecretExpiresAt;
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
     * Gets the project_name property value. The project_name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProjectName() {
        return this.projectName;
    }
    /**
     * Gets the secret property value. The secret property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSecret() {
        return this.secret;
    }
    /**
     * Gets the secret_rotated_at property value. When the current secret was issued by a rotation. Unset if the key was never rotated.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSecretRotatedAt() {
        return this.secretRotatedAt;
    }
    /**
     * Gets the secret_state property value. Whether only the current secret is valid, or the previous secret is also valid until previous_secret_expires_at.
     * @return a {@link SecretState}
     */
    @jakarta.annotation.Nullable
    public SecretState getSecretState() {
        return this.secretState;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("created_at", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("expiring_at", this.getExpiringAt());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("last_used", this.getLastUsed());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("org_id", this.getOrgId());
        writer.writeCollectionOfPrimitiveValues("permissions", this.getPermissions());
        writer.writeCollectionOfPrimitiveValues("policy_ids", this.getPolicyIds());
        writer.writeOffsetDateTimeValue("previous_secret_expires_at", this.getPreviousSecretExpiresAt());
        writer.writeStringValue("project_id", this.getProjectId());
        writer.writeStringValue("project_name", this.getProjectName());
        writer.writeStringValue("secret", this.getSecret());
        writer.writeOffsetDateTimeValue("secret_rotated_at", this.getSecretRotatedAt());
        writer.writeEnumValue("secret_state", this.getSecretState());
    }
    /**
     * Sets the created_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @param value Value to set for the created_at property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the expiring_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @param value Value to set for the expiring_at property.
     */
    public void setExpiringAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiringAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the last_used property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @param value Value to set for the last_used property.
     */
    public void setLastUsed(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastUsed = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the org_id property value. The org_id property
     * @param value Value to set for the org_id property.
     */
    public void setOrgId(@jakarta.annotation.Nullable final String value) {
        this.orgId = value;
    }
    /**
     * Sets the permissions property value. The permissions property
     * @param value Value to set for the permissions property.
     */
    public void setPermissions(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.permissions = value;
    }
    /**
     * Sets the policy_ids property value. The policy_ids property
     * @param value Value to set for the policy_ids property.
     */
    public void setPolicyIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.policyIds = value;
    }
    /**
     * Sets the previous_secret_expires_at property value. When the previous secret stops working. Unset unless a staged rotation overlap is active.
     * @param value Value to set for the previous_secret_expires_at property.
     */
    public void setPreviousSecretExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.previousSecretExpiresAt = value;
    }
    /**
     * Sets the project_id property value. The project_id property
     * @param value Value to set for the project_id property.
     */
    public void setProjectId(@jakarta.annotation.Nullable final String value) {
        this.projectId = value;
    }
    /**
     * Sets the project_name property value. The project_name property
     * @param value Value to set for the project_name property.
     */
    public void setProjectName(@jakarta.annotation.Nullable final String value) {
        this.projectName = value;
    }
    /**
     * Sets the secret property value. The secret property
     * @param value Value to set for the secret property.
     */
    public void setSecret(@jakarta.annotation.Nullable final String value) {
        this.secret = value;
    }
    /**
     * Sets the secret_rotated_at property value. When the current secret was issued by a rotation. Unset if the key was never rotated.
     * @param value Value to set for the secret_rotated_at property.
     */
    public void setSecretRotatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.secretRotatedAt = value;
    }
    /**
     * Sets the secret_state property value. Whether only the current secret is valid, or the previous secret is also valid until previous_secret_expires_at.
     * @param value Value to set for the secret_state property.
     */
    public void setSecretState(@jakarta.annotation.Nullable final SecretState value) {
        this.secretState = value;
    }
}
