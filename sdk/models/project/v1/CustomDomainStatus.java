package com.rixl.sdk.models.project.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomDomainStatus implements Parsable {
    /**
     * The error property
     */
    private String error;
    /**
     * A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     */
    private OffsetDateTime expiresAt;
    /**
     * A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     */
    private OffsetDateTime lastCheckedAt;
    /**
     * The state property
     */
    private CustomDomainState state;
    /**
     * The txt_record_name property
     */
    private String txtRecordName;
    /**
     * The txt_record_value property
     */
    private String txtRecordValue;
    /**
     * A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     */
    private OffsetDateTime verifiedAt;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomDomainStatus}
     */
    @jakarta.annotation.Nonnull
    public static CustomDomainStatus createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomDomainStatus();
    }
    /**
     * Gets the error property value. The error property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getError() {
        return this.error;
    }
    /**
     * Gets the expires_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("error", (n) -> { this.setError(n.getStringValue()); });
        deserializerMap.put("expires_at", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("last_checked_at", (n) -> { this.setLastCheckedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getEnumValue(CustomDomainState::forValue)); });
        deserializerMap.put("txt_record_name", (n) -> { this.setTxtRecordName(n.getStringValue()); });
        deserializerMap.put("txt_record_value", (n) -> { this.setTxtRecordValue(n.getStringValue()); });
        deserializerMap.put("verified_at", (n) -> { this.setVerifiedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the last_checked_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastCheckedAt() {
        return this.lastCheckedAt;
    }
    /**
     * Gets the state property value. The state property
     * @return a {@link CustomDomainState}
     */
    @jakarta.annotation.Nullable
    public CustomDomainState getState() {
        return this.state;
    }
    /**
     * Gets the txt_record_name property value. The txt_record_name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTxtRecordName() {
        return this.txtRecordName;
    }
    /**
     * Gets the txt_record_value property value. The txt_record_value property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTxtRecordValue() {
        return this.txtRecordValue;
    }
    /**
     * Gets the verified_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getVerifiedAt() {
        return this.verifiedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("error", this.getError());
        writer.writeOffsetDateTimeValue("expires_at", this.getExpiresAt());
        writer.writeOffsetDateTimeValue("last_checked_at", this.getLastCheckedAt());
        writer.writeEnumValue("state", this.getState());
        writer.writeStringValue("txt_record_name", this.getTxtRecordName());
        writer.writeStringValue("txt_record_value", this.getTxtRecordValue());
        writer.writeOffsetDateTimeValue("verified_at", this.getVerifiedAt());
    }
    /**
     * Sets the error property value. The error property
     * @param value Value to set for the error property.
     */
    public void setError(@jakarta.annotation.Nullable final String value) {
        this.error = value;
    }
    /**
     * Sets the expires_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @param value Value to set for the expires_at property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the last_checked_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @param value Value to set for the last_checked_at property.
     */
    public void setLastCheckedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastCheckedAt = value;
    }
    /**
     * Sets the state property value. The state property
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final CustomDomainState value) {
        this.state = value;
    }
    /**
     * Sets the txt_record_name property value. The txt_record_name property
     * @param value Value to set for the txt_record_name property.
     */
    public void setTxtRecordName(@jakarta.annotation.Nullable final String value) {
        this.txtRecordName = value;
    }
    /**
     * Sets the txt_record_value property value. The txt_record_value property
     * @param value Value to set for the txt_record_value property.
     */
    public void setTxtRecordValue(@jakarta.annotation.Nullable final String value) {
        this.txtRecordValue = value;
    }
    /**
     * Sets the verified_at property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @param value Value to set for the verified_at property.
     */
    public void setVerifiedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.verifiedAt = value;
    }
}
