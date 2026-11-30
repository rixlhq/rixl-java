package com.rixl.sdk.models.billing.v1;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PlanLimits implements Parsable {
    /**
     * The api_requests_per_month property
     */
    private Integer apiRequestsPerMonth;
    /**
     * The bandwidth_bytes property
     */
    private String bandwidthBytes;
    /**
     * The max_images property
     */
    private Integer maxImages;
    /**
     * The max_projects property
     */
    private Integer maxProjects;
    /**
     * The max_team_members property
     */
    private Integer maxTeamMembers;
    /**
     * The max_videos property
     */
    private Integer maxVideos;
    /**
     * The storage_bytes property
     */
    private String storageBytes;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PlanLimits}
     */
    @jakarta.annotation.Nonnull
    public static PlanLimits createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PlanLimits();
    }
    /**
     * Gets the api_requests_per_month property value. The api_requests_per_month property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getApiRequestsPerMonth() {
        return this.apiRequestsPerMonth;
    }
    /**
     * Gets the bandwidth_bytes property value. The bandwidth_bytes property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBandwidthBytes() {
        return this.bandwidthBytes;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("api_requests_per_month", (n) -> { this.setApiRequestsPerMonth(n.getIntegerValue()); });
        deserializerMap.put("bandwidth_bytes", (n) -> { this.setBandwidthBytes(n.getStringValue()); });
        deserializerMap.put("max_images", (n) -> { this.setMaxImages(n.getIntegerValue()); });
        deserializerMap.put("max_projects", (n) -> { this.setMaxProjects(n.getIntegerValue()); });
        deserializerMap.put("max_team_members", (n) -> { this.setMaxTeamMembers(n.getIntegerValue()); });
        deserializerMap.put("max_videos", (n) -> { this.setMaxVideos(n.getIntegerValue()); });
        deserializerMap.put("storage_bytes", (n) -> { this.setStorageBytes(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the max_images property value. The max_images property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxImages() {
        return this.maxImages;
    }
    /**
     * Gets the max_projects property value. The max_projects property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxProjects() {
        return this.maxProjects;
    }
    /**
     * Gets the max_team_members property value. The max_team_members property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxTeamMembers() {
        return this.maxTeamMembers;
    }
    /**
     * Gets the max_videos property value. The max_videos property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxVideos() {
        return this.maxVideos;
    }
    /**
     * Gets the storage_bytes property value. The storage_bytes property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStorageBytes() {
        return this.storageBytes;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("api_requests_per_month", this.getApiRequestsPerMonth());
        writer.writeStringValue("bandwidth_bytes", this.getBandwidthBytes());
        writer.writeIntegerValue("max_images", this.getMaxImages());
        writer.writeIntegerValue("max_projects", this.getMaxProjects());
        writer.writeIntegerValue("max_team_members", this.getMaxTeamMembers());
        writer.writeIntegerValue("max_videos", this.getMaxVideos());
        writer.writeStringValue("storage_bytes", this.getStorageBytes());
    }
    /**
     * Sets the api_requests_per_month property value. The api_requests_per_month property
     * @param value Value to set for the api_requests_per_month property.
     */
    public void setApiRequestsPerMonth(@jakarta.annotation.Nullable final Integer value) {
        this.apiRequestsPerMonth = value;
    }
    /**
     * Sets the bandwidth_bytes property value. The bandwidth_bytes property
     * @param value Value to set for the bandwidth_bytes property.
     */
    public void setBandwidthBytes(@jakarta.annotation.Nullable final String value) {
        this.bandwidthBytes = value;
    }
    /**
     * Sets the max_images property value. The max_images property
     * @param value Value to set for the max_images property.
     */
    public void setMaxImages(@jakarta.annotation.Nullable final Integer value) {
        this.maxImages = value;
    }
    /**
     * Sets the max_projects property value. The max_projects property
     * @param value Value to set for the max_projects property.
     */
    public void setMaxProjects(@jakarta.annotation.Nullable final Integer value) {
        this.maxProjects = value;
    }
    /**
     * Sets the max_team_members property value. The max_team_members property
     * @param value Value to set for the max_team_members property.
     */
    public void setMaxTeamMembers(@jakarta.annotation.Nullable final Integer value) {
        this.maxTeamMembers = value;
    }
    /**
     * Sets the max_videos property value. The max_videos property
     * @param value Value to set for the max_videos property.
     */
    public void setMaxVideos(@jakarta.annotation.Nullable final Integer value) {
        this.maxVideos = value;
    }
    /**
     * Sets the storage_bytes property value. The storage_bytes property
     * @param value Value to set for the storage_bytes property.
     */
    public void setStorageBytes(@jakarta.annotation.Nullable final String value) {
        this.storageBytes = value;
    }
}
