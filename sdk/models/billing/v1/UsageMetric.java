package com.rixl.sdk.models.billing.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UsageMetric implements Parsable {
    /**
     * A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     */
    private OffsetDateTime asOf;
    /**
     * The limit property
     */
    private String limit;
    /**
     * storage_bytes or api_requests.
     */
    private String metric;
    /**
     * The percent property
     */
    private Double percent;
    /**
     * The source property
     */
    private String source;
    /**
     * ok, warning, reached, unknown or unlimited. used is meaningless when unknown.
     */
    private String state;
    /**
     * The used property
     */
    private String used;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UsageMetric}
     */
    @jakarta.annotation.Nonnull
    public static UsageMetric createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UsageMetric();
    }
    /**
     * Gets the as_of property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getAsOf() {
        return this.asOf;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("as_of", (n) -> { this.setAsOf(n.getOffsetDateTimeValue()); });
        deserializerMap.put("limit", (n) -> { this.setLimit(n.getStringValue()); });
        deserializerMap.put("metric", (n) -> { this.setMetric(n.getStringValue()); });
        deserializerMap.put("percent", (n) -> { this.setPercent(n.getDoubleValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getStringValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getStringValue()); });
        deserializerMap.put("used", (n) -> { this.setUsed(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the limit property value. The limit property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLimit() {
        return this.limit;
    }
    /**
     * Gets the metric property value. storage_bytes or api_requests.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMetric() {
        return this.metric;
    }
    /**
     * Gets the percent property value. The percent property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPercent() {
        return this.percent;
    }
    /**
     * Gets the source property value. The source property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSource() {
        return this.source;
    }
    /**
     * Gets the state property value. ok, warning, reached, unknown or unlimited. used is meaningless when unknown.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getState() {
        return this.state;
    }
    /**
     * Gets the used property value. The used property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUsed() {
        return this.used;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("as_of", this.getAsOf());
        writer.writeStringValue("limit", this.getLimit());
        writer.writeStringValue("metric", this.getMetric());
        writer.writeDoubleValue("percent", this.getPercent());
        writer.writeStringValue("source", this.getSource());
        writer.writeStringValue("state", this.getState());
        writer.writeStringValue("used", this.getUsed());
    }
    /**
     * Sets the as_of property value. A point in time in RFC 3339 format, with up to nanosecond precision. Output uses UTC (`Z`); input may use an offset from UTC.
     * @param value Value to set for the as_of property.
     */
    public void setAsOf(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.asOf = value;
    }
    /**
     * Sets the limit property value. The limit property
     * @param value Value to set for the limit property.
     */
    public void setLimit(@jakarta.annotation.Nullable final String value) {
        this.limit = value;
    }
    /**
     * Sets the metric property value. storage_bytes or api_requests.
     * @param value Value to set for the metric property.
     */
    public void setMetric(@jakarta.annotation.Nullable final String value) {
        this.metric = value;
    }
    /**
     * Sets the percent property value. The percent property
     * @param value Value to set for the percent property.
     */
    public void setPercent(@jakarta.annotation.Nullable final Double value) {
        this.percent = value;
    }
    /**
     * Sets the source property value. The source property
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final String value) {
        this.source = value;
    }
    /**
     * Sets the state property value. ok, warning, reached, unknown or unlimited. used is meaningless when unknown.
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final String value) {
        this.state = value;
    }
    /**
     * Sets the used property value. The used property
     * @param value Value to set for the used property.
     */
    public void setUsed(@jakarta.annotation.Nullable final String value) {
        this.used = value;
    }
}
