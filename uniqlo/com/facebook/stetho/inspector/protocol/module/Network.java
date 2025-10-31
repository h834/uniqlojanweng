package com.facebook.stetho.inspector.protocol.module;

import android.content.Context;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcException;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.jsonrpc.protocol.JsonRpcError;
import com.facebook.stetho.inspector.network.AsyncPrettyPrinterInitializer;
import com.facebook.stetho.inspector.network.NetworkPeerManager;
import com.facebook.stetho.inspector.network.ResponseBodyData;
import com.facebook.stetho.inspector.network.ResponseBodyFileManager;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.inspector.protocol.module.Console;
import com.facebook.stetho.inspector.protocol.module.Page;
import com.facebook.stetho.json.annotation.JsonProperty;
import com.facebook.stetho.json.annotation.JsonValue;
import h1.v;
import java.io.IOException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class Network implements ChromeDevtoolsDomain {
    private final NetworkPeerManager mNetworkPeerManager;
    private final ResponseBodyFileManager mResponseBodyFileManager;

    /* loaded from: classes.dex */
    public static class DataReceivedParams {

        @JsonProperty(required = v.f15075w)
        public int dataLength;

        @JsonProperty(required = v.f15075w)
        public int encodedDataLength;

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public double timestamp;
    }

    /* loaded from: classes.dex */
    public static class GetResponseBodyResponse implements JsonRpcResult {

        @JsonProperty(required = v.f15075w)
        public boolean base64Encoded;

        @JsonProperty(required = v.f15075w)
        public String body;

        private GetResponseBodyResponse() {
        }
    }

    /* loaded from: classes.dex */
    public static class Initiator {

        @JsonProperty
        public List<Console.CallFrame> stackTrace;

        @JsonProperty(required = v.f15075w)
        public InitiatorType type;
    }

    /* loaded from: classes.dex */
    public enum InitiatorType {
        PARSER("parser"),
        SCRIPT("script"),
        OTHER("other");

        private final String mProtocolValue;

        InitiatorType(String str) {
            this.mProtocolValue = str;
        }

        @JsonValue
        public String getProtocolValue() {
            return this.mProtocolValue;
        }
    }

    /* loaded from: classes.dex */
    public static class LoadingFailedParams {

        @JsonProperty(required = v.f15075w)
        public String errorText;

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public double timestamp;

        @JsonProperty
        public Page.ResourceType type;
    }

    /* loaded from: classes.dex */
    public static class LoadingFinishedParams {

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public double timestamp;
    }

    /* loaded from: classes.dex */
    public static class Request {

        @JsonProperty(required = v.f15075w)
        public JSONObject headers;

        @JsonProperty(required = v.f15075w)
        public String method;

        @JsonProperty
        public String postData;

        @JsonProperty(required = v.f15075w)
        public String url;
    }

    /* loaded from: classes.dex */
    public static class RequestWillBeSentParams {

        @JsonProperty(required = v.f15075w)
        public String documentURL;

        @JsonProperty(required = v.f15075w)
        public String frameId;

        @JsonProperty(required = v.f15075w)
        public Initiator initiator;

        @JsonProperty(required = v.f15075w)
        public String loaderId;

        @JsonProperty
        public Response redirectResponse;

        @JsonProperty(required = v.f15075w)
        public Request request;

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public double timestamp;

        @JsonProperty
        public Page.ResourceType type;
    }

    /* loaded from: classes.dex */
    public static class ResourceTiming {

        @JsonProperty(required = v.f15075w)
        public double connectionEnd;

        @JsonProperty(required = v.f15075w)
        public double connectionStart;

        @JsonProperty(required = v.f15075w)
        public double dnsEnd;

        @JsonProperty(required = v.f15075w)
        public double dnsStart;

        @JsonProperty(required = v.f15075w)
        public double proxyEnd;

        @JsonProperty(required = v.f15075w)
        public double proxyStart;

        @JsonProperty(required = v.f15075w)
        public double receivedHeadersEnd;

        @JsonProperty(required = v.f15075w)
        public double requestTime;

        @JsonProperty(required = v.f15075w)
        public double sendEnd;

        @JsonProperty(required = v.f15075w)
        public double sendStart;

        @JsonProperty(required = v.f15075w)
        public double sslEnd;

        @JsonProperty(required = v.f15075w)
        public double sslStart;
    }

    /* loaded from: classes.dex */
    public static class Response {

        @JsonProperty(required = v.f15075w)
        public int connectionId;

        @JsonProperty(required = v.f15075w)
        public boolean connectionReused;

        @JsonProperty(required = v.f15075w)
        public Boolean fromDiskCache;

        @JsonProperty(required = v.f15075w)
        public JSONObject headers;

        @JsonProperty
        public String headersText;

        @JsonProperty(required = v.f15075w)
        public String mimeType;

        @JsonProperty
        public JSONObject requestHeaders;

        @JsonProperty
        public String requestHeadersTest;

        @JsonProperty(required = v.f15075w)
        public int status;

        @JsonProperty(required = v.f15075w)
        public String statusText;

        @JsonProperty
        public ResourceTiming timing;

        @JsonProperty(required = v.f15075w)
        public String url;
    }

    /* loaded from: classes.dex */
    public static class ResponseReceivedParams {

        @JsonProperty(required = v.f15075w)
        public String frameId;

        @JsonProperty(required = v.f15075w)
        public String loaderId;

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public Response response;

        @JsonProperty(required = v.f15075w)
        public double timestamp;

        @JsonProperty(required = v.f15075w)
        public Page.ResourceType type;
    }

    /* loaded from: classes.dex */
    public static class WebSocketClosedParams {

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public double timestamp;
    }

    /* loaded from: classes.dex */
    public static class WebSocketCreatedParams {

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public String url;
    }

    /* loaded from: classes.dex */
    public static class WebSocketFrame {

        @JsonProperty(required = v.f15075w)
        public boolean mask;

        @JsonProperty(required = v.f15075w)
        public int opcode;

        @JsonProperty(required = v.f15075w)
        public String payloadData;
    }

    /* loaded from: classes.dex */
    public static class WebSocketFrameErrorParams {

        @JsonProperty(required = v.f15075w)
        public String errorMessage;

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public double timestamp;
    }

    /* loaded from: classes.dex */
    public static class WebSocketFrameReceivedParams {

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public WebSocketFrame response;

        @JsonProperty(required = v.f15075w)
        public double timestamp;
    }

    /* loaded from: classes.dex */
    public static class WebSocketFrameSentParams {

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public WebSocketFrame response;

        @JsonProperty(required = v.f15075w)
        public double timestamp;
    }

    /* loaded from: classes.dex */
    public static class WebSocketHandshakeResponseReceivedParams {

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public WebSocketResponse response;

        @JsonProperty(required = v.f15075w)
        public double timestamp;
    }

    /* loaded from: classes.dex */
    public static class WebSocketRequest {

        @JsonProperty(required = v.f15075w)
        public JSONObject headers;
    }

    /* loaded from: classes.dex */
    public static class WebSocketResponse {

        @JsonProperty(required = v.f15075w)
        public JSONObject headers;

        @JsonProperty
        public String headersText;

        @JsonProperty
        public JSONObject requestHeaders;

        @JsonProperty
        public String requestHeadersText;

        @JsonProperty(required = v.f15075w)
        public int status;

        @JsonProperty(required = v.f15075w)
        public String statusText;
    }

    /* loaded from: classes.dex */
    public static class WebSocketWillSendHandshakeRequestParams {

        @JsonProperty(required = v.f15075w)
        public WebSocketRequest request;

        @JsonProperty(required = v.f15075w)
        public String requestId;

        @JsonProperty(required = v.f15075w)
        public double timestamp;

        @JsonProperty(required = v.f15075w)
        public double wallTime;
    }

    public Network(Context context) {
        NetworkPeerManager orCreateInstance = NetworkPeerManager.getOrCreateInstance(context);
        this.mNetworkPeerManager = orCreateInstance;
        this.mResponseBodyFileManager = orCreateInstance.getResponseBodyFileManager();
    }

    private GetResponseBodyResponse readResponseBody(String str) {
        GetResponseBodyResponse getResponseBodyResponse = new GetResponseBodyResponse();
        try {
            ResponseBodyData readFile = this.mResponseBodyFileManager.readFile(str);
            getResponseBodyResponse.body = readFile.data;
            getResponseBodyResponse.base64Encoded = readFile.base64Encoded;
            return getResponseBodyResponse;
        } catch (OutOfMemoryError e10) {
            throw new JsonRpcException(new JsonRpcError(JsonRpcError.ErrorCode.INTERNAL_ERROR, e10.toString(), null));
        }
    }

    @ChromeDevtoolsMethod
    public void disable(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        this.mNetworkPeerManager.removePeer(jsonRpcPeer);
    }

    @ChromeDevtoolsMethod
    public void enable(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        this.mNetworkPeerManager.addPeer(jsonRpcPeer);
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult getResponseBody(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
        try {
            return readResponseBody(jSONObject.getString("requestId"));
        } catch (IOException e10) {
            throw new JsonRpcException(new JsonRpcError(JsonRpcError.ErrorCode.INTERNAL_ERROR, e10.toString(), null));
        } catch (JSONException e11) {
            throw new JsonRpcException(new JsonRpcError(JsonRpcError.ErrorCode.INTERNAL_ERROR, e11.toString(), null));
        }
    }

    public void setPrettyPrinterInitializer(AsyncPrettyPrinterInitializer asyncPrettyPrinterInitializer) {
        Util.throwIfNull(asyncPrettyPrinterInitializer);
        this.mNetworkPeerManager.setPrettyPrinterInitializer(asyncPrettyPrinterInitializer);
    }

    @ChromeDevtoolsMethod
    public void setUserAgentOverride(JsonRpcPeer jsonRpcPeer, JSONObject jSONObject) {
    }
}
