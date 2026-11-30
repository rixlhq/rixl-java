package com.rixl.sdk.models.billing.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PlanEntitlements implements Parsable {
    /**
     * The custom_domain property
     */
    private Boolean customDomain;
    /**
     * The limits property
     */
    private PlanLimits limits;
    /**
     * The support_cases property
     */
    private Boolean supportCases;
    /**
     * The support_chat property
     */
    private Boolean supportChat;
    /**
     * The verified_domain property
     */
    private Boolean verifiedDomain;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PlanEntitlements}
     */
    @jakarta.annotation.Nonnull
    public static PlanEntitlements createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PlanEntitlements();
    }
    /**
     * Gets the custom_domain property value. The custom_domain property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCustomDomain() {
        return this.customDomain;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("custom_domain", (n) -> { this.setCustomDomain(n.getBooleanValue()); });
        deserializerMap.put("limits", (n) -> { this.setLimits(n.getObjectValue(PlanLimits::createFromDiscriminatorValue)); });
        deserializerMap.put("support_cases", (n) -> { this.setSupportCases(n.getBooleanValue()); });
        deserializerMap.put("support_chat", (n) -> { this.setSupportChat(n.getBooleanValue()); });
        deserializerMap.put("verified_domain", (n) -> { this.setVerifiedDomain(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the limits property value. The limits property
     * @return a {@link PlanLimits}
     */
    @jakarta.annotation.Nullable
    public PlanLimits getLimits() {
        return this.limits;
    }
    /**
     * Gets the support_cases property value. The support_cases property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSupportCases() {
        return this.supportCases;
    }
    /**
     * Gets the support_chat property value. The support_chat property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSupportChat() {
        return this.supportChat;
    }
    /**
     * Gets the verified_domain property value. The verified_domain property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getVerifiedDomain() {
        return this.verifiedDomain;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("custom_domain", this.getCustomDomain());
        writer.writeObjectValue("limits", this.getLimits());
        writer.writeBooleanValue("support_cases", this.getSupportCases());
        writer.writeBooleanValue("support_chat", this.getSupportChat());
        writer.writeBooleanValue("verified_domain", this.getVerifiedDomain());
    }
    /**
     * Sets the custom_domain property value. The custom_domain property
     * @param value Value to set for the custom_domain property.
     */
    public void setCustomDomain(@jakarta.annotation.Nullable final Boolean value) {
        this.customDomain = value;
    }
    /**
     * Sets the limits property value. The limits property
     * @param value Value to set for the limits property.
     */
    public void setLimits(@jakarta.annotation.Nullable final PlanLimits value) {
        this.limits = value;
    }
    /**
     * Sets the support_cases property value. The support_cases property
     * @param value Value to set for the support_cases property.
     */
    public void setSupportCases(@jakarta.annotation.Nullable final Boolean value) {
        this.supportCases = value;
    }
    /**
     * Sets the support_chat property value. The support_chat property
     * @param value Value to set for the support_chat property.
     */
    public void setSupportChat(@jakarta.annotation.Nullable final Boolean value) {
        this.supportChat = value;
    }
    /**
     * Sets the verified_domain property value. The verified_domain property
     * @param value Value to set for the verified_domain property.
     */
    public void setVerifiedDomain(@jakarta.annotation.Nullable final Boolean value) {
        this.verifiedDomain = value;
    }
}
