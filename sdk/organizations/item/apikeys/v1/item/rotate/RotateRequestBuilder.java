package com.rixl.sdk.organizations.item.apikeys.v1.item.rotate;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import com.rixl.sdk.models.apikeys.v1.RotateApiKeyResponse;
import com.rixl.sdk.models.Error;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /organizations/{org_id}/api-keys/v1/{key_id}/rotate
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RotateRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link RotateRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RotateRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{org_id}/api-keys/v1/{key_id}/rotate", pathParameters);
    }
    /**
     * Instantiates a new {@link RotateRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RotateRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{org_id}/api-keys/v1/{key_id}/rotate", rawUrl);
    }
    /**
     * RotateApiKey
     * @param body An empty body replaces the secret immediately and every earlier secret stops working. overlap_seconds stages the rotation instead: the current secret keeps working until the deadline, and staging again while an overlap is active fails. replace_pending reissues the new secret during an active overlap without moving or extending the previous secret&apos;s deadline.rotate_api_key.single_mode // overlap_seconds and replace_pending are mutually exclusive
     * @return a {@link RotateApiKeyResponse}
     * @throws Error When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public RotateApiKeyResponse post(@jakarta.annotation.Nonnull final RotatePostRequestBody body) {
        return post(body, null);
    }
    /**
     * RotateApiKey
     * @param body An empty body replaces the secret immediately and every earlier secret stops working. overlap_seconds stages the rotation instead: the current secret keeps working until the deadline, and staging again while an overlap is active fails. replace_pending reissues the new secret during an active overlap without moving or extending the previous secret&apos;s deadline.rotate_api_key.single_mode // overlap_seconds and replace_pending are mutually exclusive
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RotateApiKeyResponse}
     * @throws Error When receiving a 4XX or 5XX status code
     */
    @jakarta.annotation.Nullable
    public RotateApiKeyResponse post(@jakarta.annotation.Nonnull final RotatePostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("XXX", Error::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, RotateApiKeyResponse::createFromDiscriminatorValue);
    }
    /**
     * RotateApiKey
     * @param body An empty body replaces the secret immediately and every earlier secret stops working. overlap_seconds stages the rotation instead: the current secret keeps working until the deadline, and staging again while an overlap is active fails. replace_pending reissues the new secret during an active overlap without moving or extending the previous secret&apos;s deadline.rotate_api_key.single_mode // overlap_seconds and replace_pending are mutually exclusive
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final RotatePostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * RotateApiKey
     * @param body An empty body replaces the secret immediately and every earlier secret stops working. overlap_seconds stages the rotation instead: the current secret keeps working until the deadline, and staging again while an overlap is active fails. replace_pending reissues the new secret during an active overlap without moving or extending the previous secret&apos;s deadline.rotate_api_key.single_mode // overlap_seconds and replace_pending are mutually exclusive
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final RotatePostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link RotateRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RotateRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new RotateRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
