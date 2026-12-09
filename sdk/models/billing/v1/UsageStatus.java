package com.rixl.sdk.models.billing.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UsageStatus implements Parsable {
    /**
     * The metrics property
     */
    private java.util.List<UsageMetric> metrics;
    /**
     * The notices property
     */
    private java.util.List<UsageNotice> notices;
    /**
     * The plan_name property
     */
    private String planName;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UsageStatus}
     */
    @jakarta.annotation.Nonnull
    public static UsageStatus createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UsageStatus();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("metrics", (n) -> { this.setMetrics(n.getCollectionOfObjectValues(UsageMetric::createFromDiscriminatorValue)); });
        deserializerMap.put("notices", (n) -> { this.setNotices(n.getCollectionOfObjectValues(UsageNotice::createFromDiscriminatorValue)); });
        deserializerMap.put("plan_name", (n) -> { this.setPlanName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the metrics property value. The metrics property
     * @return a {@link java.util.List<UsageMetric>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<UsageMetric> getMetrics() {
        return this.metrics;
    }
    /**
     * Gets the notices property value. The notices property
     * @return a {@link java.util.List<UsageNotice>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<UsageNotice> getNotices() {
        return this.notices;
    }
    /**
     * Gets the plan_name property value. The plan_name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlanName() {
        return this.planName;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("metrics", this.getMetrics());
        writer.writeCollectionOfObjectValues("notices", this.getNotices());
        writer.writeStringValue("plan_name", this.getPlanName());
    }
    /**
     * Sets the metrics property value. The metrics property
     * @param value Value to set for the metrics property.
     */
    public void setMetrics(@jakarta.annotation.Nullable final java.util.List<UsageMetric> value) {
        this.metrics = value;
    }
    /**
     * Sets the notices property value. The notices property
     * @param value Value to set for the notices property.
     */
    public void setNotices(@jakarta.annotation.Nullable final java.util.List<UsageNotice> value) {
        this.notices = value;
    }
    /**
     * Sets the plan_name property value. The plan_name property
     * @param value Value to set for the plan_name property.
     */
    public void setPlanName(@jakarta.annotation.Nullable final String value) {
        this.planName = value;
    }
}
