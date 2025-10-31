package okhttp3.internal.http;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;

/* compiled from: RealInterceptorChain.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RealInterceptorChain implements Interceptor.Chain {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final RealCall f26359a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<Interceptor> f26360b;

    /* renamed from: c, reason: collision with root package name */
    public final int f26361c;

    /* renamed from: d, reason: collision with root package name */
    public final Exchange f26362d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Request f26363e;

    /* renamed from: f, reason: collision with root package name */
    public final int f26364f;

    /* renamed from: g, reason: collision with root package name */
    public final int f26365g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public int f26366i;

    /* JADX WARN: Multi-variable type inference failed */
    public RealInterceptorChain(@NotNull RealCall call, @NotNull List<? extends Interceptor> interceptors, int i10, Exchange exchange, @NotNull Request request, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(request, "request");
        this.f26359a = call;
        this.f26360b = interceptors;
        this.f26361c = i10;
        this.f26362d = exchange;
        this.f26363e = request;
        this.f26364f = i11;
        this.f26365g = i12;
        this.h = i13;
    }

    public static RealInterceptorChain d(RealInterceptorChain realInterceptorChain, int i10, Exchange exchange, Request request, int i11) {
        int i12;
        int i13;
        int i14;
        if ((i11 & 1) != 0) {
            i10 = realInterceptorChain.f26361c;
        }
        int i15 = i10;
        if ((i11 & 2) != 0) {
            exchange = realInterceptorChain.f26362d;
        }
        Exchange exchange2 = exchange;
        if ((i11 & 4) != 0) {
            request = realInterceptorChain.f26363e;
        }
        Request request2 = request;
        if ((i11 & 8) != 0) {
            i12 = realInterceptorChain.f26364f;
        } else {
            i12 = 0;
        }
        if ((i11 & 16) != 0) {
            i13 = realInterceptorChain.f26365g;
        } else {
            i13 = 0;
        }
        if ((i11 & 32) != 0) {
            i14 = realInterceptorChain.h;
        } else {
            i14 = 0;
        }
        realInterceptorChain.getClass();
        Intrinsics.checkNotNullParameter(request2, "request");
        return new RealInterceptorChain(realInterceptorChain.f26359a, realInterceptorChain.f26360b, i15, exchange2, request2, i12, i13, i14);
    }

    @Override // okhttp3.Interceptor.Chain
    @NotNull
    public final Request a() {
        return this.f26363e;
    }

    @Override // okhttp3.Interceptor.Chain
    @NotNull
    public final Response b(@NotNull Request request) {
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(request, "request");
        List<Interceptor> list = this.f26360b;
        int size = list.size();
        boolean z13 = false;
        int i10 = this.f26361c;
        if (i10 < size) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f26366i++;
            Exchange exchange = this.f26362d;
            if (exchange != null) {
                if (exchange.f26266c.b(request.f26109a)) {
                    if (this.f26366i == 1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        throw new IllegalStateException(("network interceptor " + list.get(i10 - 1) + " must call proceed() exactly once").toString());
                    }
                } else {
                    throw new IllegalStateException(("network interceptor " + list.get(i10 - 1) + " must retain the same host and port").toString());
                }
            }
            int i11 = i10 + 1;
            RealInterceptorChain d5 = d(this, i11, null, request, 58);
            Interceptor interceptor = list.get(i10);
            Response intercept = interceptor.intercept(d5);
            if (intercept != null) {
                if (exchange != null) {
                    if (i11 < list.size() && d5.f26366i != 1) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (!z11) {
                        throw new IllegalStateException(("network interceptor " + interceptor + " must call proceed() exactly once").toString());
                    }
                }
                if (intercept.f26133i != null) {
                    z13 = true;
                }
                if (z13) {
                    return intercept;
                }
                throw new IllegalStateException(("interceptor " + interceptor + " returned a response with no body").toString());
            }
            throw new NullPointerException("interceptor " + interceptor + " returned null");
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // okhttp3.Interceptor.Chain
    public final RealConnection c() {
        Exchange exchange = this.f26362d;
        if (exchange == null) {
            return null;
        }
        return exchange.f26269f;
    }
}
