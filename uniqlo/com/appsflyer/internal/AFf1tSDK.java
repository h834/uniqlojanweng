package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.appsflyer.share.LinkGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public final class AFf1tSDK extends AFf1qSDK<String> {
    private final String AFLogger;
    private final String afInfoLog;
    private final LinkGenerator.ResponseListener force;

    /* renamed from: i, reason: collision with root package name */
    @NonNull
    private final UUID f7767i;

    /* renamed from: v, reason: collision with root package name */
    private final Map<String, String> f7768v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    private final LinkGenerator f7769w;

    public AFf1tSDK(@NonNull AFd1fSDK aFd1fSDK, @NonNull UUID uuid, @NonNull String str, @NonNull Map<String, String> map, String str2, LinkGenerator.ResponseListener responseListener, @NonNull LinkGenerator linkGenerator) {
        super(AFf1ySDK.ONELINK, new AFf1ySDK[]{AFf1ySDK.RC_CDN}, aFd1fSDK, uuid.toString());
        this.f7767i = uuid;
        this.AFLogger = str;
        this.f7768v = new HashMap(map);
        this.force = responseListener;
        this.afInfoLog = str2;
        this.f7769w = linkGenerator;
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final void AFInAppEventType() {
        ResponseNetwork responseNetwork;
        super.AFInAppEventType();
        LinkGenerator.ResponseListener responseListener = this.force;
        if (responseListener != null) {
            if (this.values == AFe1fSDK.SUCCESS && (responseNetwork = ((AFf1qSDK) this).f7765d) != null) {
                responseListener.onResponse((String) responseNetwork.getBody());
                return;
            }
            Throwable d5 = d();
            if (d5 instanceof ParsingException) {
                if (((ParsingException) d5).getRawResponse().isSuccessful()) {
                    responseListener.onResponseError("Can't parse one link data");
                    return;
                } else {
                    responseListener.onResponse(this.f7769w.generateLink());
                    return;
                }
            }
            responseListener.onResponse(this.f7769w.generateLink());
        }
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final AFe1uSDK<String> AFKeystoreWrapper(@NonNull String str) {
        return this.f7766e.AFKeystoreWrapper(this.AFLogger, this.f7768v, this.afInfoLog, this.f7767i, str);
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final boolean a_() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final AppsFlyerRequestListener e() {
        return null;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final boolean force() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final long valueOf() {
        return 3000L;
    }
}
