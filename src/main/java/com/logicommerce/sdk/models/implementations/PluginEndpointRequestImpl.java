package com.logicommerce.sdk.models.implementations;

import java.util.List;
import java.util.Map;
import com.logicommerce.sdk.enums.ApiPluginsAuthenticationType;
import com.logicommerce.sdk.models.PluginEndpointRequest;
import com.logicommerce.sdk.resources.MultipartPart;

/**
 * <p>PluginEndpointRequestImpl class.</p>
 *
 * @author LogiCommerce
 * @since 2.7.1
 */
public class PluginEndpointRequestImpl implements PluginEndpointRequest {

	private String httpMethod;

	private String path;

	private String body;

	private Map<String, List<String>> queryParams;

	private Map<String, List<String>> headers;

	private ApiPluginsAuthenticationType authenticationType;

	private List<MultipartPart> parts = List.of();

	public PluginEndpointRequestImpl() {}

	public PluginEndpointRequestImpl(
		String httpMethod,
		String path,
		String body,
		Map<String, List<String>> queryParams,
		Map<String, List<String>> headers
	) {
		this.httpMethod = httpMethod;
		this.path = path;
		this.body = body;
		this.queryParams = queryParams;
		this.headers = headers;
	}

	public PluginEndpointRequestImpl(
		String httpMethod,
		String path,
		String body,
		Map<String, List<String>> queryParams,
		Map<String, List<String>> headers,
		ApiPluginsAuthenticationType authenticationType
	) {
		this(httpMethod, path, body, queryParams, headers);
		this.authenticationType = authenticationType;
	}

	/**
	 * <p>Constructor with the parts of a multipart/form-data request.</p>
	 *
	 * @param httpMethod a {@link String} object
	 * @param path a {@link String} object
	 * @param body a {@link String} object
	 * @param queryParams a {@link Map} object
	 * @param headers a {@link Map} object
	 * @param authenticationType a {@link ApiPluginsAuthenticationType} object
	 * @param parts a {@link List} of {@link MultipartPart}
	 * @since 2.10.0
	 */
	public PluginEndpointRequestImpl(
		String httpMethod,
		String path,
		String body,
		Map<String, List<String>> queryParams,
		Map<String, List<String>> headers,
		ApiPluginsAuthenticationType authenticationType,
		List<MultipartPart> parts
	) {
		this(httpMethod, path, body, queryParams, headers, authenticationType);
		this.parts = List.copyOf(parts);
	}

	/** {@inheritDoc} */
	@Override
	public String getHttpMethod() {
		return httpMethod;
	}

	/** {@inheritDoc} */
	@Override
	public String getEndpointPath() {
		return path;
	}

	/** {@inheritDoc} */
	@Override
	public String getBody() {
		return body;
	}

	/** {@inheritDoc} */
	@Override
	public Map<String, List<String>> getQueryParams() {
		return queryParams;
	}

	/** {@inheritDoc} */
	@Override
	public Map<String, List<String>> getHeaders() {
		return headers;
	}

	/** {@inheritDoc} */
	@Override
	public ApiPluginsAuthenticationType getAuthenticationType() {
		return authenticationType;
	}

	/** {@inheritDoc} */
	@Override
	public List<MultipartPart> getParts() {
		return parts;
	}

}
