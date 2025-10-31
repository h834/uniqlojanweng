package com.google.android.recaptcha.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.d0;
import zr.l0;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzbk {
    public zzbk() {
        new ConcurrentHashMap();
        zzc();
    }

    @NotNull
    public static final Set zza(@NotNull Context context) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                linkedHashSet.add(zznz.TRANSPORT_WIFI);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(0)) {
                linkedHashSet.add(zznz.TRANSPORT_CELLULAR);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                linkedHashSet.add(zznz.TRANSPORT_VPN);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(3)) {
                linkedHashSet.add(zznz.TRANSPORT_ETHERNET);
            }
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                linkedHashSet.add(zznz.NET_CAPABILITY_VALIDATED);
            }
            return linkedHashSet;
        } catch (Exception unused) {
            return d0.f39238a;
        }
    }

    public static final boolean zzb(@NotNull Context context) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            connectivityManager = (ConnectivityManager) systemService;
            activeNetwork = connectivityManager.getActiveNetwork();
        } catch (Exception unused) {
        }
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        if (!networkCapabilities.hasCapability(16)) {
            return false;
        }
        return true;
    }

    private static final Map zzc() {
        LinkedHashMap g4 = l0.g(new Pair(0, zznz.NET_CAPABILITY_MMS), new Pair(1, zznz.NET_CAPABILITY_SUPL), new Pair(2, zznz.NET_CAPABILITY_DUN), new Pair(3, zznz.NET_CAPABILITY_FOTA), new Pair(4, zznz.NET_CAPABILITY_IMS), new Pair(5, zznz.NET_CAPABILITY_CBS), new Pair(6, zznz.NET_CAPABILITY_WIFI_P2P), new Pair(7, zznz.NET_CAPABILITY_IA), new Pair(8, zznz.NET_CAPABILITY_RCS), new Pair(9, zznz.NET_CAPABILITY_XCAP), new Pair(10, zznz.NET_CAPABILITY_EIMS), new Pair(11, zznz.NET_CAPABILITY_NOT_METERED), new Pair(12, zznz.NET_CAPABILITY_INTERNET), new Pair(13, zznz.NET_CAPABILITY_NOT_RESTRICTED), new Pair(14, zznz.NET_CAPABILITY_TRUSTED), new Pair(15, zznz.NET_CAPABILITY_NOT_VPN));
        int i10 = Build.VERSION.SDK_INT;
        g4.put(17, zznz.NET_CAPABILITY_CAPTIVE_PORTAL);
        g4.put(16, zznz.NET_CAPABILITY_VALIDATED);
        g4.put(18, zznz.NET_CAPABILITY_NOT_ROAMING);
        g4.put(19, zznz.NET_CAPABILITY_FOREGROUND);
        g4.put(20, zznz.NET_CAPABILITY_NOT_CONGESTED);
        g4.put(21, zznz.NET_CAPABILITY_NOT_SUSPENDED);
        if (i10 >= 29) {
            g4.put(23, zznz.NET_CAPABILITY_MCX);
        }
        if (i10 >= 30) {
            g4.put(25, zznz.NET_CAPABILITY_TEMPORARILY_NOT_METERED);
        }
        if (i10 >= 31) {
            g4.put(32, zznz.NET_CAPABILITY_HEAD_UNIT);
            g4.put(29, zznz.NET_CAPABILITY_ENTERPRISE);
        }
        if (i10 >= 33) {
            g4.put(35, zznz.NET_CAPABILITY_PRIORITIZE_BANDWIDTH);
            g4.put(34, zznz.NET_CAPABILITY_PRIORITIZE_LATENCY);
            g4.put(33, zznz.NET_CAPABILITY_MMTEL);
        }
        return g4;
    }
}
