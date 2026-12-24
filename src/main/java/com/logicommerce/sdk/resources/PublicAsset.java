package com.logicommerce.sdk.resources;

/**
 * <p>A public file of the plugin, stored with {@link PublicAssets}.</p>
 *
 * @author Logicommerce
 * @since 2.10.0
 * @param name the file name: the SHA-256 of its content in lowercase hexadecimal, a dot and its extension
 * @param url the public and absolute address of the file, which never changes
 * @param size the size of the file in bytes
 */
public record PublicAsset(String name, String url, long size) {

}
