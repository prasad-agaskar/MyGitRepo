package com.necsws.snap.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class CompressionUtil {

	public static String compressJsonString(String json) throws Exception {
		ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
		try (GZIPOutputStream stream = new GZIPOutputStream(byteStream)) {
			stream.write(json.getBytes(StandardCharsets.UTF_8));
		}
		return Base64.getEncoder().encodeToString(byteStream.toByteArray());
	}
	
	public static String decompressJsonString(String json) throws Exception {
		try {
			byte[] gzipJson = Base64.getDecoder().decode(json.replace("\n", ""));
			try (GZIPInputStream stream = new GZIPInputStream(new ByteArrayInputStream(gzipJson))) {
				StringBuilder jsonBuilder = new StringBuilder();
				byte[] buffer = new byte[8192];
				int numRead = stream.read(buffer);
				while (numRead > 0) {
					jsonBuilder.append(new String(buffer, 0, numRead));
					numRead = stream.read(buffer);
				}
				return jsonBuilder.toString();
			}
		} catch (Exception e) {
			throw new Exception("Failed to decompress yellow pages document", e);
		}
	}

}
