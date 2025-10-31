package com.facebook.stetho.inspector.protocol.module;

import com.facebook.stetho.inspector.console.ConsolePeerManager;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.json.annotation.JsonProperty;
import com.facebook.stetho.json.annotation.JsonValue;
import h1.v;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class Console implements ChromeDevtoolsDomain {

    /* loaded from: classes.dex */
    public static class CallFrame {

        @JsonProperty(required = v.f15075w)
        public int columnNumber;

        @JsonProperty(required = v.f15075w)
        public String functionName;

        @JsonProperty(required = v.f15075w)
        public int lineNumber;

        @JsonProperty(required = v.f15075w)
        public String url;

        public CallFrame() {
        }

        public CallFrame(String str, String str2, int i10, int i11) {
            this.functionName = str;
            this.url = str2;
            this.lineNumber = i10;
            this.columnNumber = i11;
        }
    }

    /* loaded from: classes.dex */
    public static class ConsoleMessage {

        @JsonProperty(required = v.f15075w)
        public MessageLevel level;

        @JsonProperty(required = v.f15075w)
        public MessageSource source;

        @JsonProperty(required = v.f15075w)
        public String text;
    }

    /* loaded from: classes.dex */
    public static class MessageAddedRequest {

        @JsonProperty(required = v.f15075w)
        public ConsoleMessage message;
    }

    /* loaded from: classes.dex */
    public enum MessageLevel {
        LOG("log"),
        WARNING("warning"),
        ERROR("error"),
        DEBUG("debug");

        private final String mProtocolValue;

        MessageLevel(String str) {
            this.mProtocolValue = str;
        }

        @JsonValue
        public String getProtocolValue() {
            return this.mProtocolValue;
        }
    }

    /* loaded from: classes.dex */
    public enum MessageSource {
        XML("xml"),
        JAVASCRIPT("javascript"),
        NETWORK("network"),
        CONSOLE_API("console-api"),
        STORAGE("storage"),
        APPCACHE("appcache"),
        RENDERING("rendering"),
        CSS("css"),
        SECURITY("security"),
        OTHER("other");

        private final String mProtocolValue;

        MessageSource(String str) {
            this.mProtocolValue = str;
        }

        @JsonValue
        public String getProtocolValue() {
            return this.mProtocolValue;
        }
    }

    @ChromeDevtoolsMethod
    public void disable(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        ConsolePeerManager.getOrCreateInstance().removePeer(jsonRpcPeer);
    }

    @ChromeDevtoolsMethod
    public void enable(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        ConsolePeerManager.getOrCreateInstance().addPeer(jsonRpcPeer);
    }
}
