package com.facebook.stetho.inspector.protocol.module;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.json.annotation.JsonProperty;
import h1.v;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class HeapProfiler implements ChromeDevtoolsDomain {

    /* loaded from: classes.dex */
    public static class ProfileHeader {

        @JsonProperty(required = v.f15075w)
        public String title;

        @JsonProperty(required = v.f15075w)
        public int uid;

        private ProfileHeader() {
        }
    }

    /* loaded from: classes.dex */
    public static class ProfileHeaderResponse implements JsonRpcResult {

        @JsonProperty(required = v.f15075w)
        public List<ProfileHeader> headers;

        private ProfileHeaderResponse() {
        }
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult getProfileHeaders(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        ProfileHeaderResponse profileHeaderResponse = new ProfileHeaderResponse();
        profileHeaderResponse.headers = Collections.emptyList();
        return profileHeaderResponse;
    }
}
