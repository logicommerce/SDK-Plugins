package com.logicommerce.sdk.models;

import java.util.List;
import java.util.Map;
import com.logicommerce.sdk.enums.ApiPluginsAuthenticationType;
import com.logicommerce.sdk.resources.MultipartPart;

/**
 * <p>PluginEndpointRequest interface.</p>
 *
 * @author LogiCommerce
 * @since 2.7.1
 */
public interface PluginEndpointRequest {

	/** 
	 * <p>getHttpMethod. HTTP method of the request (e.g., "GET", "POST", "PUT", "DELETE", etc.)</p> * 
	 * 
	 * @return a {@link java.lang.String String} object representing the HTTP method of the request	
	 **/
	String getHttpMethod();

	/** 
	 * <p>getEndpointPath. The path of the endpoint being invoked</p> 
	 *  
	 * @return a {@link java.lang.String String} object representing the path of the endpoint being invoked 
	 **/
	String getEndpointPath();

	/** 
	 * <p>getBody. The body of the request as a String. If the request has no body, this will be null.</p>
	 *  
	 * @return a {@link java.lang.String String} object representing the body of the request, or null if there is no body 
	 **/
	String getBody();

	/**
	 * <p>getHeaders. map with header names as keys and lists of header values as values</p>
	 *  
	 * @return a {@link java.util.Map Map} object 
	 **/
	Map<String, List<String>> getHeaders();

	/** 
	 * <p>getQueryParams. map with query parameter names as keys and lists of parameter values as values</p>
	 *  
	 * @return a {@link java.util.Map Map} object
	 **/
	Map<String, List<String>> getQueryParams();

	/**
	 * <p>getAuthenticationType. Type of the api-plugins authentication definition that authenticated the request.
	 * It is set by LogiCommerce, so the caller cannot forge it. Use it to restrict endpoints to a kind of caller,
	 * for example JWT for the storefront and HEADER for a third party.</p>
	 *
	 * @return the {@link ApiPluginsAuthenticationType}, or null when it is unknown
	 * @since 2.9.1
	 **/
	default ApiPluginsAuthenticationType getAuthenticationType() {
		return null;
	}

	/**
	 * <p>getParts. Parts of a multipart/form-data request body, in the order they were received. File parts keep
	 * their bytes as they were sent: read files from their parts, because their bytes do not survive the conversion to
	 * text of {@link #getBody()}. With a multipart body, {@link #getBody()} has the whole body as text only when it is
	 * up to 1 MB, and is null when it is larger. When the body cannot be split into parts, the parts are empty and
	 * {@link #getBody()} has the whole body as text, as in previous versions.</p>
	 *
	 * @return an unmodifiable {@link java.util.List List} of {@link MultipartPart}, empty when the request is not
	 * multipart/form-data
	 * @since 2.10.0
	 **/
	default List<MultipartPart> getParts() {
		return List.of();
	}

}
