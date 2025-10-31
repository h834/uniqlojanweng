package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.h0;
import androidx.lifecycle.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Fragment.kt */
/* loaded from: classes.dex */
public final class b0 {
    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(@NotNull Bundle result, @NotNull Fragment fragment, @NotNull String requestKey) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(result, "result");
        h0 w10 = fragment.w();
        h0.o oVar = w10.f3428l.get(requestKey);
        if (oVar != null) {
            if (oVar.f3456a.b().isAtLeast(k.b.STARTED)) {
                oVar.e(result, requestKey);
                if (!h0.H(2)) {
                    Log.v("FragmentManager", "Setting fragment result with key " + requestKey + " and result " + result);
                    return;
                }
                return;
            }
        }
        w10.f3427k.put(requestKey, result);
        if (!h0.H(2)) {
        }
    }
}
