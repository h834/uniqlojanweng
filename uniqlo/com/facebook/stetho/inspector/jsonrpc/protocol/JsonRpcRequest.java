package com.facebook.stetho.inspector.jsonrpc.protocol;

import com.facebook.stetho.json.annotation.JsonProperty;
import h1.v;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JsonRpcRequest {

    /* renamed from: id, reason: collision with root package name */
    @JsonProperty
    public Long f7953id;

    @JsonProperty(required = v.f15075w)
    public String method;

    @JsonProperty
    public JSONObject params;

    public JsonRpcRequest() {
    }

    public JsonRpcRequest(Long l10, String str, JSONObject jSONObject) {
        this.f7953id = l10;
        this.method = str;
        this.params = jSONObject;
    }
}
