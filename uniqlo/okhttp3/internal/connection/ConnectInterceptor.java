package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConnectInterceptor.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ConnectInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ConnectInterceptor f26259a = new ConnectInterceptor();

    private ConnectInterceptor() {
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        boolean z10;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain chain2 = (RealInterceptorChain) chain;
        RealCall realCall = chain2.f26359a;
        realCall.getClass();
        Intrinsics.checkNotNullParameter(chain2, "chain");
        synchronized (realCall) {
            if (realCall.f26303w) {
                if (!realCall.f26302v) {
                    if (!realCall.u) {
                        Unit unit = Unit.f21786a;
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } else {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } else {
                throw new IllegalStateException("released".toString());
            }
        }
        ExchangeFinder exchangeFinder = realCall.f26298q;
        Intrinsics.c(exchangeFinder);
        OkHttpClient client = realCall.f26290a;
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain2, "chain");
        try {
            int i10 = chain2.f26364f;
            int i11 = chain2.f26365g;
            int i12 = chain2.h;
            int i13 = client.J;
            boolean z11 = client.f26073f;
            if (!Intrinsics.a(chain2.f26363e.f26110b, "GET")) {
                z10 = true;
            } else {
                z10 = false;
            }
            Exchange exchange = new Exchange(realCall, realCall.f26294e, exchangeFinder, exchangeFinder.a(i10, i11, i12, i13, z11, z10).j(client, chain2));
            realCall.f26301t = exchange;
            realCall.f26305y = exchange;
            synchronized (realCall) {
                realCall.u = true;
                realCall.f26302v = true;
            }
            if (!realCall.f26304x) {
                return RealInterceptorChain.d(chain2, 0, exchange, null, 61).b(chain2.f26363e);
            }
            throw new IOException("Canceled");
        } catch (IOException e10) {
            exchangeFinder.c(e10);
            throw new RouteException(e10);
        } catch (RouteException e11) {
            exchangeFinder.c(e11.f26340b);
            throw e11;
        }
    }
}
