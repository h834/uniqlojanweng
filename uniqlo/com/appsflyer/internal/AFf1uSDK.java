package com.appsflyer.internal;

import android.content.Context;
import android.os.Build;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import zr.l0;

/* loaded from: classes.dex */
public abstract class AFf1uSDK extends AFf1qSDK<String> {

    @NotNull
    private final AFf1ySDK AFLogger;

    @NotNull
    private final AFd1sSDK afInfoLog;

    @NotNull
    private final Map<String, Object> force;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private final AFg1uSDK f7770i;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final AFg1mSDK f7771v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final AFd1pSDK f7772w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1uSDK(@NotNull AFf1ySDK aFf1ySDK, @NotNull AFf1ySDK[] aFf1ySDKArr, @NotNull AFd1fSDK aFd1fSDK, String str, @NotNull Map<String, ? extends Object> map) {
        super(aFf1ySDK, aFf1ySDKArr, aFd1fSDK, null);
        Intrinsics.checkNotNullParameter(aFf1ySDK, "");
        Intrinsics.checkNotNullParameter(aFf1ySDKArr, "");
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        Intrinsics.checkNotNullParameter(map, "");
        this.AFLogger = aFf1ySDK;
        this.force = map;
        AFd1sSDK valueOf = aFd1fSDK.valueOf();
        Intrinsics.checkNotNullExpressionValue(valueOf, "");
        this.afInfoLog = valueOf;
        AFd1pSDK AFInAppEventType = aFd1fSDK.AFInAppEventType();
        Intrinsics.checkNotNullExpressionValue(AFInAppEventType, "");
        this.f7772w = AFInAppEventType;
        AFg1mSDK AFLogger = aFd1fSDK.AFLogger();
        Intrinsics.checkNotNullExpressionValue(AFLogger, "");
        this.f7771v = AFLogger;
        AFg1uSDK currency = aFd1fSDK.getCurrency();
        Intrinsics.checkNotNullExpressionValue(currency, "");
        this.f7770i = currency;
    }

    public String AFInAppEventType(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        return null;
    }

    public void AFKeystoreWrapper(@NotNull Map<String, Object> map, String str) {
        Intrinsics.checkNotNullParameter(map, "");
        map.put("app_id", this.afInfoLog.valueOf.AFKeystoreWrapper.getPackageName());
        String AFInAppEventParameterName = AFd1sSDK.AFInAppEventParameterName();
        if (AFInAppEventParameterName != null) {
            map.put("cuid", AFInAppEventParameterName);
        }
        Context context = this.afInfoLog.valueOf.AFKeystoreWrapper;
        map.put("app_version_name", AFb1vSDK.values(context, context.getPackageName()));
        if (AFLogger()) {
            map.put("event_timestamp", Long.valueOf(this.f7771v.AFInAppEventType()));
        }
        if (str != null) {
            map.put("billing_lib_version", str);
        }
    }

    public boolean AFLogger() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final AppsFlyerRequestListener e() {
        return null;
    }

    @Override // com.appsflyer.internal.AFf1qSDK
    public final boolean force() {
        return true;
    }

    public String valueOf(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        return null;
    }

    public abstract AFe1uSDK<String> values(@NotNull Map<String, Object> map, @NotNull String str, String str2);

    @Override // com.appsflyer.internal.AFf1qSDK
    public final AFe1uSDK<String> AFKeystoreWrapper(@NotNull String str) {
        AFe1hSDK aFe1hSDK;
        Intrinsics.checkNotNullParameter(str, "");
        Map<String, Object> l10 = l0.l(this.force);
        String AFInAppEventType = AFInAppEventType(l10);
        String valueOf = valueOf(l10);
        Map<String, Object> l11 = l0.l(l10);
        AFKeystoreWrapper(l11, AFInAppEventType);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String AFInAppEventType2 = this.afInfoLog.AFInAppEventType();
        boolean z10 = true;
        if (!(AFInAppEventType2 == null || kotlin.text.n.k(AFInAppEventType2))) {
            linkedHashMap.put("advertising_id", AFInAppEventType2);
        }
        AFa1cSDK AFInAppEventType3 = AFb1uSDK.AFInAppEventType(this.afInfoLog.valueOf.AFKeystoreWrapper);
        String str2 = null;
        String str3 = AFInAppEventType3 != null ? AFInAppEventType3.valueOf : null;
        if (!(str3 == null || kotlin.text.n.k(str3))) {
            linkedHashMap.put("oaid", str3);
        }
        AFa1cSDK AFInAppEventType4 = AFb1uSDK.AFInAppEventType(this.afInfoLog.valueOf.AFKeystoreWrapper.getContentResolver());
        String str4 = AFInAppEventType4 != null ? AFInAppEventType4.valueOf : null;
        if (!(str4 == null || kotlin.text.n.k(str4))) {
            linkedHashMap.put("amazon_aid", str4);
        }
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            String valueOf2 = ((AFf1qSDK) this).unregisterClient.valueOf(this.f7772w);
            if (!(valueOf2 == null || kotlin.text.n.k(valueOf2))) {
                linkedHashMap.put("imei", valueOf2);
            }
        } else {
            l11.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
        }
        AFd1sSDK aFd1sSDK = this.afInfoLog;
        String AFInAppEventType5 = AFb1jSDK.AFInAppEventType(aFd1sSDK.valueOf, aFd1sSDK.values);
        if (AFInAppEventType5 == null) {
            AFInAppEventType5 = "";
        }
        linkedHashMap.put("appsflyer_id", AFInAppEventType5);
        linkedHashMap.put("os_version", String.valueOf(Build.VERSION.SDK_INT));
        linkedHashMap.put("sdk_version", "6.14.2");
        if (valueOf != null && !kotlin.text.n.k(valueOf)) {
            z10 = false;
        }
        if (!z10) {
            linkedHashMap.put("sdk_connector_version", valueOf);
        }
        l11.put("device_data", linkedHashMap);
        this.f7770i.valueOf(l11, this.AFLogger);
        AFe1uSDK<String> values = values(l11, str, AFInAppEventType);
        if (values != null && (aFe1hSDK = values.AFKeystoreWrapper) != null) {
            str2 = aFe1hSDK.AFKeystoreWrapper;
        }
        if (str2 != null) {
            String jSONObject = new JSONObject(l11).toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(toString());
            sb2.append(": preparing data: ");
            sb2.append(jSONObject);
            AFb1kSDK.AFInAppEventType(sb2.toString());
            ((AFf1qSDK) this).registerClient.values(str2, jSONObject);
        }
        return values;
    }
}
