package com.appsflyer.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.appsflyer.AFLogger;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import us.e;

/* loaded from: classes.dex */
public final class AFi1wSDK extends AFi1xSDK {

    @Metadata
    /* renamed from: com.appsflyer.internal.AFi1wSDK$5, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass5 extends ms.j implements Function1<Network, NetworkInfo> {
        public AnonymousClass5() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
        public final NetworkInfo invoke(Network network) {
            ConnectivityManager connectivityManager = AFi1wSDK.this.AFKeystoreWrapper;
            Intrinsics.c(connectivityManager);
            return connectivityManager.getNetworkInfo(network);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFi1wSDK(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
    }

    private static boolean AFKeystoreWrapper(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities == null || !networkCapabilities.hasTransport(4) || networkCapabilities.hasCapability(15)) {
            return false;
        }
        return true;
    }

    @Override // com.appsflyer.internal.AFi1xSDK
    public final boolean AFInAppEventParameterName() {
        Network[] allNetworks;
        try {
            ConnectivityManager connectivityManager = this.AFKeystoreWrapper;
            if (connectivityManager == null || (allNetworks = connectivityManager.getAllNetworks()) == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (Network network : allNetworks) {
                ConnectivityManager connectivityManager2 = this.AFKeystoreWrapper;
                Intrinsics.c(connectivityManager2);
                NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities(network);
                if (networkCapabilities != null) {
                    arrayList.add(networkCapabilities);
                }
            }
            if (arrayList.isEmpty()) {
                return false;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (AFKeystoreWrapper((NetworkCapabilities) it.next())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            AFLogger.afErrorLog("Failed collecting ivc data", e10);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFi1xSDK
    @NotNull
    public final String values() {
        Network[] allNetworks;
        boolean z10;
        Sequence lVar;
        Object obj;
        ConnectivityManager connectivityManager = this.AFKeystoreWrapper;
        if (connectivityManager != null && (allNetworks = connectivityManager.getAllNetworks()) != null) {
            Intrinsics.checkNotNullParameter(allNetworks, "<this>");
            if (allNetworks.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                lVar = us.l.a();
            } else {
                lVar = new zr.l(allNetworks);
            }
            if (lVar != null) {
                e.a aVar = new e.a(us.p.d(lVar, new AnonymousClass5()));
                while (true) {
                    if (aVar.hasNext()) {
                        obj = aVar.next();
                        if (AFi1xSDK.valueOf((NetworkInfo) obj)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                NetworkInfo networkInfo = (NetworkInfo) obj;
                if (networkInfo != null) {
                    int type = networkInfo.getType();
                    if (type != 0) {
                        if (type != 1) {
                            return "unknown";
                        }
                        return "WIFI";
                    }
                    return "MOBILE";
                }
            }
        }
        return "unknown";
    }
}
