package com.newlife.app.network;

import org.json.JSONObject;

import okhttp3.ResponseBody;
import retrofit2.Response;

public final class ApiErrorParser {

    private ApiErrorParser() {
    }

    public static String parse(Response<?> response, String fallback) {
        try {
            ResponseBody errorBody = response.errorBody();
            if (errorBody != null) {
                String raw = errorBody.string();
                if (!raw.isEmpty()) {
                    JSONObject json = new JSONObject(raw);
                    String message = json.optString("message", "");
                    if (!message.isEmpty()) {
                        return message;
                    }
                }
            }
        } catch (Exception ignored) {
        }
        return fallback + " (HTTP " + response.code() + ")";
    }
}
