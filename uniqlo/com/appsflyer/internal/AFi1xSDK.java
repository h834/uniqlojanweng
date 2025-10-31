package com.appsflyer.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.appsflyer.AFLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: classes.dex */
public abstract class AFi1xSDK {

    @NotNull
    public static final AFa1vSDK AFa1vSDK = new AFa1vSDK(null);
    ConnectivityManager AFKeystoreWrapper;
    private final TelephonyManager values;

    @Metadata
    /* loaded from: classes.dex */
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        public /* synthetic */ AFa1vSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AFi1xSDK(@NotNull Context context) {
        ConnectivityManager connectivityManager;
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("connectivity");
        if (systemService instanceof ConnectivityManager) {
            connectivityManager = (ConnectivityManager) systemService;
        } else {
            connectivityManager = null;
        }
        this.AFKeystoreWrapper = connectivityManager;
        Object systemService2 = context.getSystemService("phone");
        this.values = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
    }

    public static boolean valueOf(NetworkInfo networkInfo) {
        if (networkInfo != null) {
            return networkInfo.isConnectedOrConnecting();
        }
        return false;
    }

    public abstract boolean AFInAppEventParameterName();

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:7:0x0009, B:9:0x000f, B:14:0x001b), top: B:6:0x0009 }] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AFi1uSDK AFInAppEventType() {
        Throwable th2;
        String str;
        String str2;
        boolean z10;
        String str3 = null;
        try {
            TelephonyManager telephonyManager = this.values;
            if (telephonyManager != null) {
                str2 = telephonyManager.getSimOperatorName();
                try {
                    str3 = telephonyManager.getNetworkOperatorName();
                    if (str3 != null && str3.length() != 0) {
                        z10 = false;
                        if (z10) {
                            if (telephonyManager.getPhoneType() == 2) {
                                str3 = "CDMA";
                            }
                        }
                    }
                    z10 = true;
                    if (z10) {
                    }
                } catch (Throwable th3) {
                    str = str3;
                    str3 = str2;
                    th2 = th3;
                    AFLogger.afErrorLog("Exception while collecting network info. ", th2);
                    str2 = str3;
                    str3 = str;
                    return new AFi1uSDK(values(), str3, str2, AFInAppEventParameterName());
                }
            } else {
                str2 = null;
            }
        } catch (Throwable th4) {
            th2 = th4;
            str = null;
        }
        return new AFi1uSDK(values(), str3, str2, AFInAppEventParameterName());
    }

    @NotNull
    public abstract String values();
}
