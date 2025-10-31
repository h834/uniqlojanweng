package n5;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkStateTracker.kt */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f24095a;

    static {
        String f10 = g5.l.f("NetworkStateTracker");
        Intrinsics.checkNotNullExpressionValue(f10, "tagWithPrefix(\"NetworkStateTracker\")");
        f24095a = f10;
    }

    @NotNull
    public static final l5.c a(@NotNull ConnectivityManager connectivityManager) {
        boolean z10;
        boolean z11;
        NetworkCapabilities a10;
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z12 = true;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            z10 = true;
        } else {
            z10 = false;
        }
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        try {
            a10 = q5.k.a(connectivityManager, q5.l.a(connectivityManager));
        } catch (SecurityException e10) {
            g5.l.d().c(f24095a, "Unable to validate active network", e10);
        }
        if (a10 != null) {
            z11 = q5.k.b(a10, 16);
            boolean a11 = q0.a.a(connectivityManager);
            if (activeNetworkInfo != null || activeNetworkInfo.isRoaming()) {
                z12 = false;
            }
            return new l5.c(z10, z11, a11, z12);
        }
        z11 = false;
        boolean a112 = q0.a.a(connectivityManager);
        if (activeNetworkInfo != null) {
        }
        z12 = false;
        return new l5.c(z10, z11, a112, z12);
    }
}
