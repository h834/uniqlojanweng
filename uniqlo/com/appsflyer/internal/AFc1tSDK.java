package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFe1aSDK;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFc1tSDK {
    public String AFInAppEventParameterName;
    public Intent AFInAppEventType;
    public Map<String, String> AFKeystoreWrapper;
    public String[] AFLogger;

    /* renamed from: d, reason: collision with root package name */
    public final AFd1fSDK f7708d;
    public long unregisterClient;
    public DeepLinkListener valueOf;

    @NonNull
    public List<List<String>> values = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final List<String> f7709e = new ArrayList();

    public AFc1tSDK(@NonNull AFd1fSDK aFd1fSDK) {
        this.f7708d = aFd1fSDK;
    }

    private static void valueOf(Map<String, String> map) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFb1rSDK.AFInAppEventParameterName().AFInAppEventType;
        if (appsFlyerConversionListener != null) {
            try {
                StringBuilder sb2 = new StringBuilder("Calling onAppOpenAttribution with:\n");
                sb2.append(map.toString());
                AFLogger.afDebugLog(sb2.toString());
                appsFlyerConversionListener.onAppOpenAttribution(map);
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getLocalizedMessage(), th2);
            }
        }
    }

    private Uri values(Object obj, Iterator<String> it) {
        while (obj != JSONObject.NULL) {
            if (!it.hasNext()) {
                Uri parse = Uri.parse(obj.toString());
                if (parse == null || parse.getScheme() == null || parse.getHost() == null) {
                    return null;
                }
                return parse;
            }
            try {
                obj = new JSONObject(obj.toString()).get(it.next());
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("recursiveSearch error", e10);
                return null;
            }
        }
        return null;
    }

    public final void AFInAppEventParameterName(AFc1oSDK aFc1oSDK, Intent intent, Context context) {
        AFd1kSDK aFd1kSDK = (AFd1kSDK) this.f7708d;
        if (context != null) {
            aFd1kSDK.values.AFKeystoreWrapper = context.getApplicationContext();
        }
        if (!AFInAppEventType(intent, context, aFc1oSDK) && this.valueOf != null && this.f7708d.valueOf().values.valueOf("appsFlyerCount", 0) == 0 && !this.f7708d.AFInAppEventType().AFKeystoreWrapper("ddl_sent")) {
            AFc1qSDK aFc1qSDK = new AFc1qSDK();
            AFe1aSDK w10 = this.f7708d.w();
            w10.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(new AFf1iSDK(aFc1qSDK, this.f7708d)));
        }
        this.f7708d.AFInAppEventType().AFKeystoreWrapper("ddl_sent", true);
    }

    public final void AFInAppEventType(String str, DeepLinkResult.Error error) {
        if (this.valueOf != null) {
            AFLogger.INSTANCE.d(AFg1bSDK.DDL, "Error occurred: ".concat(String.valueOf(str)));
            AFInAppEventParameterName(new DeepLinkResult(null, error));
        } else {
            values(str);
        }
    }

    public final void AFKeystoreWrapper(Context context, AFc1oSDK aFc1oSDK, Uri uri) {
        AFf1hSDK aFf1hSDK = new AFf1hSDK(context, aFc1oSDK, uri, this.f7709e);
        AFe1aSDK w10 = this.f7708d.w();
        w10.AFInAppEventParameterName.execute(new AFe1aSDK.AnonymousClass4(aFf1hSDK));
        this.AFInAppEventType = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[LOOP:0: B:42:0x0047->B:54:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean AFInAppEventType(Intent intent, Context context, AFc1oSDK aFc1oSDK) {
        String string;
        Uri values;
        Uri uri = null;
        Uri data = (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) ? null : intent.getData();
        Intent intent2 = this.AFInAppEventType;
        Uri data2 = (intent2 == null || !"android.intent.action.VIEW".equals(intent2.getAction())) ? null : intent2.getData();
        if (intent == null) {
            AFLogger.afDebugLog("Could not extract deeplink from null intent");
        } else {
            Bundle extras = intent.getExtras();
            if (!this.values.isEmpty() && extras != null) {
                Iterator<List<String>> it = this.values.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List<String> next = it.next();
                    if (next != null) {
                        Iterator<String> it2 = next.iterator();
                        if (it2.hasNext() && (string = extras.getString(it2.next())) != null) {
                            values = values(string, it2);
                            if (values == null) {
                                StringBuilder sb2 = new StringBuilder("Found deeplink in push payload at ");
                                sb2.append(next.toString());
                                AFLogger.afDebugLog(sb2.toString());
                                List<List<String>> list = this.values;
                                Intrinsics.checkNotNullParameter("payloadKey", "");
                                Map<String, Object> AFKeystoreWrapper = AFb1rSDK.AFKeystoreWrapper(aFc1oSDK.valueOf);
                                Intrinsics.checkNotNullExpressionValue(AFKeystoreWrapper, "");
                                AFKeystoreWrapper.put("payloadKey", list);
                                AFc1pSDK aFc1pSDK = aFc1oSDK.AFInAppEventParameterName;
                                if (aFc1pSDK != null) {
                                    aFc1pSDK.AFInAppEventParameterName(aFc1oSDK.valueOf);
                                }
                                uri = values;
                            }
                        }
                    }
                    values = null;
                    if (values == null) {
                    }
                }
            }
        }
        if (data != null) {
            AFj1xSDK aFj1xSDK = new AFj1xSDK(intent);
            if (!aFj1xSDK.AFInAppEventParameterName("af_consumed")) {
                aFj1xSDK.valueOf("af_consumed", System.currentTimeMillis());
                AFKeystoreWrapper(context, aFc1oSDK, data);
                return true;
            }
            StringBuilder sb3 = new StringBuilder("skipping re-use of previously consumed deep link: ");
            sb3.append(data.toString());
            sb3.append(" w/af_consumed");
            AFLogger.afInfoLog(sb3.toString());
            return false;
        }
        if (data2 != null) {
            AFj1xSDK aFj1xSDK2 = new AFj1xSDK(this.AFInAppEventType);
            if (!aFj1xSDK2.AFInAppEventParameterName("af_consumed")) {
                aFj1xSDK2.valueOf("af_consumed", System.currentTimeMillis());
                AFKeystoreWrapper(context, aFc1oSDK, data2);
                return true;
            }
            StringBuilder sb4 = new StringBuilder("skipping re-use of previously consumed trampoline deep link: ");
            sb4.append(data2.toString());
            sb4.append(" w/af_consumed");
            AFLogger.afInfoLog(sb4.toString());
            return false;
        }
        if (uri != null) {
            AFj1xSDK aFj1xSDK3 = new AFj1xSDK(intent);
            if (!aFj1xSDK3.AFInAppEventParameterName("af_consumed")) {
                aFj1xSDK3.valueOf("af_consumed", System.currentTimeMillis());
                AFKeystoreWrapper(context, aFc1oSDK, uri);
                return true;
            }
            StringBuilder sb5 = new StringBuilder("skipping re-use of previously consumed deep link from push: ");
            sb5.append(uri.toString());
            sb5.append(" w/af_consumed");
            AFLogger.afInfoLog(sb5.toString());
            return false;
        }
        AFLogger.afDebugLog("No deep link detected");
        return false;
    }

    private static void values(String str) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFb1rSDK.AFInAppEventParameterName().AFInAppEventType;
        if (appsFlyerConversionListener != null) {
            try {
                AFLogger.afDebugLog("Calling onAppOpenAttributionFailure with: ".concat(String.valueOf(str)));
                appsFlyerConversionListener.onAttributionFailure(str);
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getLocalizedMessage(), th2);
            }
        }
    }

    public final void AFInAppEventParameterName(Map<String, String> map) {
        DeepLinkResult deepLinkResult;
        if (this.valueOf != null) {
            try {
                try {
                    DeepLink values = DeepLink.values(map);
                    values.AFInAppEventParameterName.put("is_deferred", false);
                    deepLinkResult = new DeepLinkResult(values, null);
                } catch (JSONException e10) {
                    AFLogger.INSTANCE.e(AFg1bSDK.DDL, "Error occurred", e10, true);
                    deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
                }
                AFInAppEventParameterName(deepLinkResult);
                return;
            } catch (Throwable th2) {
                AFInAppEventParameterName(new DeepLinkResult(null, null));
                throw th2;
            }
        }
        valueOf(map);
    }

    public final void AFInAppEventParameterName(DeepLinkResult deepLinkResult) {
        if (this.valueOf != null) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1bSDK aFg1bSDK = AFg1bSDK.DDL;
            StringBuilder sb2 = new StringBuilder("Calling onDeepLinking with:\n");
            sb2.append(deepLinkResult.toString());
            aFLogger.d(aFg1bSDK, sb2.toString());
            try {
                this.valueOf.onDeepLinking(deepLinkResult);
                return;
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getLocalizedMessage(), th2);
                return;
            }
        }
        AFLogger.INSTANCE.d(AFg1bSDK.DDL, "skipping, no callback registered");
    }
}
