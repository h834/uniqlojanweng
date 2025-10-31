package an;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkInterceptor.kt */
/* loaded from: classes2.dex */
public final class f1 implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ConnectivityManager f1488a;

    public f1(@NotNull ConnectivityManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.f1488a = manager;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        boolean z10;
        Intrinsics.checkNotNullParameter(chain, "chain");
        NetworkInfo activeNetworkInfo = this.f1488a.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            z10 = activeNetworkInfo.isConnected();
        } else {
            z10 = false;
        }
        if (z10) {
            RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
            return realInterceptorChain.b(realInterceptorChain.f26363e);
        }
        throw new NetworkNotAvailableException(((RealInterceptorChain) chain).f26363e.f26109a.f26037i);
    }
}
