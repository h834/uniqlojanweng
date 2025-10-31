package com.facebook.stetho.inspector.jsonrpc.protocol;

import com.facebook.stetho.json.annotation.JsonProperty;
import h1.v;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JsonRpcResponse {

    @JsonProperty
    public JSONObject error;

    /* renamed from: id, reason: collision with root package name */
    @JsonProperty(required = v.f15075w)
    public long f7954id;

    @JsonProperty
    public JSONObject result;
}
