package com.logicommerce.sdk.resources;

import java.util.Collection;
import java.util.List;

/**
 * <p>Public files of the plugin, served by the CDN of the platform at an address that never changes, such as the
 * scripts, style sheets, fonts, animations and images that a page loads.</p>
 *
 * <p>A file is named by its content: the SHA-256 of its bytes in lowercase hexadecimal, a dot and its extension, which
 * sets the type it is served with (js, json, css, woff2, riv, webp, avif, png or jpg). Since a name always has the same content, a file never changes and
 * it is served with an immutable cache. Files are kept apart by commerce and plugin: a plugin cannot read or write the
 * files of another plugin or another commerce.</p>
 *
 * @author Logicommerce
 * @since 2.10.0
 */
public interface PublicAssets {

	/**
	 * Pattern of a valid file name.
	 */
	String NAME_PATTERN = "^[0-9a-f]{64}\\.(js|json|css|woff2|riv|webp|avif|png|jpg)$";

	/**
	 * Maximum size in bytes of a file.
	 */
	int MAX_FILE_SIZE = 5 * 1024 * 1024;

	/**
	 * <p>Finds the files that exist among the given names.</p>
	 *
	 * @param names a {@link Collection} of file names
	 * @return a {@link List} of {@link PublicAsset}, one for each name that exists. A name that does not match
	 * {@link #NAME_PATTERN} is never found
	 * @throws PluginResourceException if the storage is not available
	 */
	List<PublicAsset> find(Collection<String> names) throws PluginResourceException;

	/**
	 * <p>Stores a file. Storing a file that already exists leaves it as it was, because its name fixes its
	 * content.</p>
	 *
	 * @param name a {@link String} that matches {@link #NAME_PATTERN}
	 * @param content the bytes of the file, at most {@link #MAX_FILE_SIZE}
	 * @return the stored {@link PublicAsset}
	 * @throws IllegalArgumentException if the name does not match {@link #NAME_PATTERN}, the content is larger than
	 * {@link #MAX_FILE_SIZE} or its SHA-256 is not the one in its name
	 * @throws PluginResourceException if the storage is not available
	 */
	PublicAsset store(String name, byte[] content) throws PluginResourceException;

}
