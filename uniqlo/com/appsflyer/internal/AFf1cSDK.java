package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes.dex */
public final class AFf1cSDK extends AFf1gSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int afDebugLog = 1;
    private static char[] afErrorLog = {23026, 40071, 54075, 2513, 19552};
    private static long afRDLog = 3502435465110685848L;
    private static int afWarnLog;
    private final AFg1mSDK afVerboseLog;

    /* renamed from: i, reason: collision with root package name */
    private final AFd1sSDK f7733i;

    /* renamed from: v, reason: collision with root package name */
    private final AFd1nSDK f7734v;

    /* renamed from: w, reason: collision with root package name */
    private final String f7735w;

    public AFf1cSDK(@NonNull String str, @NonNull AFd1fSDK aFd1fSDK) {
        super(new AFg1kSDK(aFd1fSDK.afInfoLog().AFKeystoreWrapper), aFd1fSDK, str);
        this.f7733i = aFd1fSDK.valueOf();
        this.f7734v = aFd1fSDK.afInfoLog();
        this.f7735w = str;
        this.afVerboseLog = aFd1fSDK.AFLogger();
    }

    private static void a(int i10, int i11, char c10, Object[] objArr) {
        char c11;
        char c12;
        AFj1gSDK aFj1gSDK = new AFj1gSDK();
        long[] jArr = new long[i11];
        aFj1gSDK.valueOf = 0;
        int i12 = $11 + 11;
        $10 = i12 % 128;
        int i13 = i12 % 2;
        while (true) {
            int i14 = aFj1gSDK.valueOf;
            if (i14 < i11) {
                c11 = '=';
            } else {
                c11 = '\\';
            }
            if (c11 == '\\') {
                break;
            }
            int i15 = $11 + 35;
            $10 = i15 % 128;
            int i16 = i15 % 2;
            jArr[i14] = (((char) (afErrorLog[i10 + i14] ^ 3814697783794912765L)) ^ (i14 * (3814697783794912765L ^ afRDLog))) ^ c10;
            aFj1gSDK.valueOf = i14 + 1;
        }
        char[] cArr = new char[i11];
        aFj1gSDK.valueOf = 0;
        while (true) {
            int i17 = aFj1gSDK.valueOf;
            if (i17 < i11) {
                c12 = 'O';
            } else {
                c12 = '?';
            }
            if (c12 != 'O') {
                objArr[0] = new String(cArr);
                return;
            } else {
                cArr[i17] = (char) jArr[i17];
                aFj1gSDK.valueOf = i17 + 1;
            }
        }
    }

    private void v() {
        int i10 = afWarnLog + 25;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        this.afInfoLog.AFKeystoreWrapper("sentRegisterRequestToAF", true);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        int i12 = afWarnLog + 53;
        afDebugLog = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.internal.AFf1gSDK
    public final void AFInAppEventParameterName(AFa1pSDK aFa1pSDK) {
        int i10 = afWarnLog + 73;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
    }

    @Override // com.appsflyer.internal.AFf1gSDK
    public final void AFInAppEventType(AFa1pSDK aFa1pSDK) {
        int i10 = afWarnLog + 29;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
    }

    @Override // com.appsflyer.internal.AFf1gSDK
    public final void AFKeystoreWrapper(AFa1pSDK aFa1pSDK) {
        char c10;
        boolean z10;
        boolean z11;
        int i10 = afWarnLog + 45;
        afDebugLog = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = '2';
        } else {
            c10 = 'H';
        }
        if (c10 != '2') {
            super.AFKeystoreWrapper(aFa1pSDK);
            Context context = this.f7734v.AFKeystoreWrapper;
            AFb1rSDK AFInAppEventParameterName = AFb1rSDK.AFInAppEventParameterName();
            if (context != null) {
                if (!AFInAppEventParameterName.valueOf()) {
                    PackageManager packageManager = context.getPackageManager();
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                        aFa1pSDK.values("app_version_code", Integer.toString(packageInfo.versionCode));
                        aFa1pSDK.values("app_version_name", packageInfo.versionName);
                        aFa1pSDK.values("app_name", packageManager.getApplicationLabel(packageInfo.applicationInfo).toString());
                        aFa1pSDK.values("installDate", AFb1rSDK.AFInAppEventType(new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US), packageInfo.firstInstallTime));
                    } catch (Throwable th2) {
                        AFLogger.afErrorLog("Exception while collecting application version info.", th2);
                    }
                    this.afVerboseLog.AFInAppEventParameterName(aFa1pSDK.AFInAppEventType());
                    aFa1pSDK.AFInAppEventType().remove("ivc");
                    String values = AFb1rSDK.values();
                    if (values != null) {
                        int i11 = afWarnLog + 23;
                        afDebugLog = i11 % 128;
                        int i12 = i11 % 2;
                        aFa1pSDK.values("appUserId", values);
                    }
                    try {
                        aFa1pSDK.values("model", Build.MODEL);
                        Object[] objArr = new Object[1];
                        a((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 5, (char) (37997 - TextUtils.getOffsetAfter("", 0)), objArr);
                        aFa1pSDK.values(((String) objArr[0]).intern(), Build.BRAND);
                    } catch (Throwable th3) {
                        AFLogger.afErrorLog("Exception while collecting device brand and model.", th3);
                    }
                    if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        aFa1pSDK.values(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
                    }
                    AFa1cSDK AFInAppEventType = AFb1uSDK.AFInAppEventType(context.getContentResolver());
                    if (AFInAppEventType != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        int i13 = afWarnLog + 119;
                        afDebugLog = i13 % 128;
                        int i14 = i13 % 2;
                        aFa1pSDK.values("amazon_aid", AFInAppEventType.valueOf);
                        aFa1pSDK.values("amazon_aid_limit", String.valueOf(AFInAppEventType.values));
                    }
                    aFa1pSDK.values("devkey", ((AFf1qSDK) this).unregisterClient.AFLogger);
                    aFa1pSDK.values("uid", AFb1jSDK.AFInAppEventType(this.f7734v, this.afInfoLog));
                    aFa1pSDK.values("af_gcm_token", this.f7735w);
                    aFa1pSDK.values("launch_counter", Integer.toString(this.afInfoLog.valueOf("appsFlyerCount", 0)));
                    aFa1pSDK.values("sdk", Integer.toString(Build.VERSION.SDK_INT));
                    String AFLogger = this.f7733i.AFLogger();
                    if (AFLogger != null) {
                        aFa1pSDK.values(AppsFlyerProperties.CHANNEL, AFLogger);
                        return;
                    }
                    return;
                }
                AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
                throw new IllegalStateException("CustomerUserId not set, register is not sent");
            }
            throw new IllegalStateException("Context is not provided, can't send register request");
        }
        super.AFKeystoreWrapper(aFa1pSDK);
        Context context2 = this.f7734v.AFKeystoreWrapper;
        AFb1rSDK.AFInAppEventParameterName();
        throw null;
    }

    @Override // com.appsflyer.internal.AFf1gSDK, com.appsflyer.internal.AFf1qSDK
    public final boolean force() {
        char c10;
        boolean z10;
        char c11;
        int i10 = afWarnLog + 75;
        int i11 = i10 % 128;
        afDebugLog = i11;
        if (i10 % 2 == 0) {
            c10 = 'F';
        } else {
            c10 = 'H';
        }
        if (c10 != 'F') {
            z10 = false;
        } else {
            z10 = true;
        }
        int i12 = i11 + 9;
        afWarnLog = i12 % 128;
        if (i12 % 2 != 0) {
            c11 = '.';
        } else {
            c11 = 'L';
        }
        if (c11 == 'L') {
            return z10;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFf1gSDK
    public final void valueOf(AFa1pSDK aFa1pSDK) {
        boolean z10;
        int i10 = afWarnLog + 55;
        afDebugLog = i10 % 128;
        if (i10 % 2 != 0) {
            String AFInAppEventType = this.f7733i.AFInAppEventType();
            if (AFInAppEventType != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                aFa1pSDK.values("advertiserId", AFInAppEventType);
            }
            int i11 = afDebugLog + 117;
            afWarnLog = i11 % 128;
            if (i11 % 2 == 0) {
                return;
            } else {
                throw null;
            }
        }
        this.f7733i.AFInAppEventType();
        throw null;
    }

    @Override // com.appsflyer.internal.AFf1gSDK
    public final void values(AFa1pSDK aFa1pSDK) {
        char c10;
        int i10 = afDebugLog + 19;
        afWarnLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = 'V';
        } else {
            c10 = '0';
        }
        if (c10 != 'V') {
            return;
        }
        int i11 = 62 / 0;
    }

    @Override // com.appsflyer.internal.AFf1qSDK, com.appsflyer.internal.AFf1xSDK
    public final void AFInAppEventType() {
        super.AFInAppEventType();
        ResponseNetwork responseNetwork = ((AFf1qSDK) this).f7765d;
        if (!(responseNetwork != null)) {
            return;
        }
        int i10 = afWarnLog + 89;
        afDebugLog = i10 % 128;
        int i11 = i10 % 2;
        if (!(responseNetwork.isSuccessful() ? false : true)) {
            v();
            int i12 = afWarnLog + 27;
            afDebugLog = i12 % 128;
            int i13 = i12 % 2;
        }
    }
}
