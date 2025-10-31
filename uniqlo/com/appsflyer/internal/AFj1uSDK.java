package com.appsflyer.internal;

import android.net.Uri;
import com.appsflyer.AFLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: classes.dex */
public final class AFj1uSDK {

    @NotNull
    public static final String AFInAppEventParameterName;

    @NotNull
    public static final String AFInAppEventType;

    @NotNull
    public static String AFLogger;

    @NotNull
    public static final AFa1ySDK AFa1ySDK = new AFa1ySDK(null);

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f7820d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f7821e;

    @NotNull
    public static final String registerClient;

    @NotNull
    public static final String unregisterClient;

    @NotNull
    public static final String valueOf;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private static final String f7822w;

    @NotNull
    public final AFj1rSDK AFKeystoreWrapper;

    @NotNull
    public final AFd1sSDK values;

    @Metadata
    /* loaded from: classes.dex */
    public static final class AFa1ySDK {
        private AFa1ySDK() {
        }

        public /* synthetic */ AFa1ySDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        String str = AFb1rSDK.valueOf;
        sb2.append(str);
        sb2.append("/androidevent?app_id=");
        String obj = sb2.toString();
        f7822w = obj;
        StringBuilder sb3 = new StringBuilder("https://%sattr.%s/api/v");
        sb3.append(obj);
        AFInAppEventParameterName = sb3.toString();
        AFInAppEventType = "https://%sadrevenue.%s/api/v2/generic/v6.14.2/android?app_id=";
        valueOf = "https://%sadrevenue.%s/api/v2/log/AdImpression/v6.14.2/android?app_id=";
        StringBuilder sb4 = new StringBuilder("https://%sconversions.%s/api/v");
        sb4.append(obj);
        f7821e = sb4.toString();
        StringBuilder sb5 = new StringBuilder("https://%slaunches.%s/api/v");
        sb5.append(obj);
        registerClient = sb5.toString();
        StringBuilder sb6 = new StringBuilder("https://%sinapps.%s/api/v");
        sb6.append(obj);
        f7820d = sb6.toString();
        unregisterClient = "https://%smonitorsdk.%s/api/remote-debug/v2.0?app_id=";
        StringBuilder sb7 = new StringBuilder("https://%svalidate.%s/api/v");
        sb7.append(str);
        sb7.append("/androidevent?buildnumber=6.14.2&app_id=");
        AFLogger = sb7.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AFj1uSDK(@NotNull AFd1sSDK aFd1sSDK) {
        this(aFd1sSDK, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(aFd1sSDK, "");
    }

    public static String AFInAppEventParameterName() {
        return "https://aps-webhandler.appsflyer.com/api/trigger";
    }

    public static String AFInAppEventType(String str, boolean z10) {
        String str2;
        StringBuilder o10 = a0.a.o(str);
        if (!z10) {
            str2 = "&buildnumber=6.14.2";
        } else {
            str2 = "";
        }
        o10.append(str2);
        return o10.toString();
    }

    public static Uri.Builder valueOf(Uri.Builder builder, String str, String str2) {
        String str3;
        if (str != null && str2 != null) {
            builder.appendQueryParameter("af_sig", AFb1mSDK.AFInAppEventParameterName(str2.concat(str), str));
            return builder;
        }
        if (str == null) {
            str3 = "devKey";
        } else {
            str3 = "timestamp";
        }
        AFLogger.afErrorLog(str3.concat(" is null at attempt to generate ddl event url"), new IllegalStateException(str3.concat(" is null")));
        return builder;
    }

    @NotNull
    public final String AFKeystoreWrapper(@NotNull AFh1jSDK aFh1jSDK) {
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        if (aFh1jSDK instanceof AFh1fSDK) {
            return this.AFKeystoreWrapper.AFInAppEventParameterName("https://%ssdk-services.%s/validate-android-signature");
        }
        if (aFh1jSDK instanceof AFh1iSDK) {
            StringBuilder o10 = a0.a.o(this.AFKeystoreWrapper.AFInAppEventParameterName(AFLogger));
            o10.append(this.values.valueOf.AFKeystoreWrapper.getPackageName());
            return o10.toString();
        }
        throw new UnsupportedOperationException();
    }

    public final String values(String str) {
        String str2;
        StringBuilder o10 = a0.a.o(str);
        String AFLogger2 = this.values.AFLogger();
        if (AFLogger2 != null) {
            str2 = "&channel=".concat(AFLogger2);
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        o10.append(str2);
        return o10.toString();
    }

    private AFj1uSDK(@NotNull AFd1sSDK aFd1sSDK, @NotNull AFj1rSDK aFj1rSDK) {
        Intrinsics.checkNotNullParameter(aFd1sSDK, "");
        Intrinsics.checkNotNullParameter(aFj1rSDK, "");
        this.values = aFd1sSDK;
        this.AFKeystoreWrapper = aFj1rSDK;
    }

    public /* synthetic */ AFj1uSDK(AFd1sSDK aFd1sSDK, AFj1rSDK aFj1rSDK, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFd1sSDK, (i10 & 2) != 0 ? new AFj1oSDK() : aFj1rSDK);
    }
}
