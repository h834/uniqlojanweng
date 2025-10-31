package com.appsflyer.internal;

import com.appsflyer.AFPurchaseDetails;
import com.appsflyer.AppsFlyerInAppPurchaseValidationCallback;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import yr.h;
import zr.l0;

@Metadata
/* loaded from: classes.dex */
public final class AFf1kSDK extends AFf1uSDK {

    @NotNull
    private final AppsFlyerProperties AFLogger;
    private final AppsFlyerInAppPurchaseValidationCallback afInfoLog;
    private final Map<String, String> force;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private final AFj1ySDK f7755i;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final AFPurchaseDetails f7756w;

    /* loaded from: classes.dex */
    public static final class AFa1vSDK extends RuntimeException {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AFf1kSDK(@NotNull AFd1fSDK aFd1fSDK, @NotNull AppsFlyerProperties appsFlyerProperties, @NotNull AFPurchaseDetails aFPurchaseDetails, Map<String, String> map, AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback) {
        this(aFd1fSDK, appsFlyerProperties, aFPurchaseDetails, map, appsFlyerInAppPurchaseValidationCallback, null, 32, null);
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        Intrinsics.checkNotNullParameter(appsFlyerProperties, "");
        Intrinsics.checkNotNullParameter(aFPurchaseDetails, "");
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final void AFInAppEventType() {
        Object a10;
        super.AFInAppEventType();
        Throwable d5 = d();
        if (d5 != null && !(d5 instanceof AFf1vSDK)) {
            if (d5 instanceof AFf1zSDK) {
                AFKeystoreWrapper("No dev key", -1);
            } else if (d5 instanceof AFa1vSDK) {
                AFKeystoreWrapper("One or more of provided arguments is empty", -1);
            } else {
                AFKeystoreWrapper("Error while sending request to server", -1);
            }
        }
        ResponseNetwork responseNetwork = ((AFf1qSDK) this).f7765d;
        if (responseNetwork != null) {
            if (responseNetwork.getStatusCode() == 200) {
                try {
                    h.a aVar = yr.h.f37737b;
                    AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback = this.afInfoLog;
                    if (appsFlyerInAppPurchaseValidationCallback != null) {
                        appsFlyerInAppPurchaseValidationCallback.onInAppPurchaseValidationFinished(AFj1sSDK.valueOf(new JSONObject((String) responseNetwork.getBody())));
                        a10 = Unit.f21786a;
                    } else {
                        a10 = null;
                    }
                } catch (Throwable th2) {
                    h.a aVar2 = yr.h.f37737b;
                    a10 = yr.i.a(th2);
                }
                if (yr.h.a(a10) != null) {
                    AFKeystoreWrapper("Error while trying to parse JSON response", responseNetwork.getStatusCode());
                    return;
                }
                return;
            }
            AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback2 = this.afInfoLog;
            if (appsFlyerInAppPurchaseValidationCallback2 != null) {
                appsFlyerInAppPurchaseValidationCallback2.onInAppPurchaseValidationError(l0.f(new Pair("error_code", Integer.valueOf(responseNetwork.getStatusCode())), new Pair("error_message", responseNetwork.getBody())));
            }
        }
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void AFKeystoreWrapper(@NotNull Map<String, Object> map, String str) {
        boolean z10;
        Map<String, Object> valueOf;
        Intrinsics.checkNotNullParameter(map, "");
        super.AFKeystoreWrapper(map, str);
        List e10 = zr.p.e(this.f7756w.getPurchaseToken(), this.f7756w.getProductId(), this.f7756w.getPrice(), this.f7756w.getCurrency());
        if (!(e10 instanceof Collection) || !e10.isEmpty()) {
            Iterator it = e10.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() == 0) {
                    z10 = true;
                    break;
                }
            }
        }
        z10 = false;
        if (!z10) {
            map.put("purchase_token", this.f7756w.getPurchaseToken());
            map.put("product_id", this.f7756w.getProductId());
            map.put("revenue", this.f7756w.getPrice());
            map.put("currency", this.f7756w.getCurrency());
            map.put("purchase_type", this.f7756w.getPurchaseType().getValue());
            Map<String, String> map2 = this.force;
            if (!(map2 == null || map2.isEmpty())) {
                map.put("extra_event_values", this.force);
            }
            String string = this.AFLogger.getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
            if (string == null || string.length() == 0) {
                valueOf = l0.d();
            } else {
                valueOf = AFj1sSDK.valueOf(new JSONObject(string));
            }
            map.put("custom_data", valueOf);
            return;
        }
        throw new AFa1vSDK();
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final AFe1uSDK<String> values(@NotNull Map<String, Object> map, @NotNull String str, String str2) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(str, "");
        return this.f7766e.AFInAppEventType(map, str);
    }

    public /* synthetic */ AFf1kSDK(AFd1fSDK aFd1fSDK, AppsFlyerProperties appsFlyerProperties, AFPurchaseDetails aFPurchaseDetails, Map map, AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback, AFj1ySDK aFj1ySDK, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFd1fSDK, appsFlyerProperties, aFPurchaseDetails, map, appsFlyerInAppPurchaseValidationCallback, (i10 & 32) != 0 ? new AFj1tSDK() : aFj1ySDK);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AFf1kSDK(@NotNull AFd1fSDK aFd1fSDK, @NotNull AppsFlyerProperties appsFlyerProperties, @NotNull AFPurchaseDetails aFPurchaseDetails, Map<String, String> map, AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback, @NotNull AFj1ySDK aFj1ySDK) {
        super(AFf1ySDK.MANUAL_PURCHASE_VALIDATION, new AFf1ySDK[]{AFf1ySDK.RC_CDN, AFf1ySDK.FETCH_ADVERTISING_ID}, aFd1fSDK, null, l0.d());
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        Intrinsics.checkNotNullParameter(appsFlyerProperties, "");
        Intrinsics.checkNotNullParameter(aFPurchaseDetails, "");
        Intrinsics.checkNotNullParameter(aFj1ySDK, "");
        this.AFLogger = appsFlyerProperties;
        this.f7756w = aFPurchaseDetails;
        this.force = map;
        this.afInfoLog = appsFlyerInAppPurchaseValidationCallback;
        this.f7755i = aFj1ySDK;
        this.valueOf.add(AFf1ySDK.CONVERSION);
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    @NotNull
    public final String AFInAppEventType(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        return this.f7755i.AFInAppEventType();
    }

    private final void AFKeystoreWrapper(String str, int i10) {
        AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback = this.afInfoLog;
        if (appsFlyerInAppPurchaseValidationCallback != null) {
            appsFlyerInAppPurchaseValidationCallback.onInAppPurchaseValidationError(l0.f(new Pair("error_code", Integer.valueOf(i10)), new Pair("error_message", str)));
        }
    }
}
