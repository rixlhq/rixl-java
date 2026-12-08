package com.rixl.sdk.media.v1.projects.item.videos.item.poster;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import com.rixl.sdk.media.v1.projects.item.videos.item.poster.frame.FrameRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /media/v1/projects/{project_id}/videos/{video_id}/poster
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PosterRequestBuilder extends BaseRequestBuilder {
    /**
     * The frame property
     * @return a {@link FrameRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public FrameRequestBuilder frame() {
        return new FrameRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link PosterRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PosterRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/media/v1/projects/{project_id}/videos/{video_id}/poster", pathParameters);
    }
    /**
     * Instantiates a new {@link PosterRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PosterRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/media/v1/projects/{project_id}/videos/{video_id}/poster", rawUrl);
    }
}
