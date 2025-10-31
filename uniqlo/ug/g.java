package ug;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.perf.util.k;
import java.io.IOException;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* compiled from: InstrumentOkHttpEnqueueCallback.java */
/* loaded from: classes2.dex */
public final class g implements Callback {

    /* renamed from: a, reason: collision with root package name */
    public final Callback f32587a;

    /* renamed from: b, reason: collision with root package name */
    public final sg.c f32588b;

    /* renamed from: c, reason: collision with root package name */
    public final k f32589c;

    /* renamed from: d, reason: collision with root package name */
    public final long f32590d;

    public g(Callback callback, xg.d dVar, k kVar, long j10) {
        this.f32587a = callback;
        this.f32588b = new sg.c(dVar);
        this.f32590d = j10;
        this.f32589c = kVar;
    }

    @Override // okhttp3.Callback
    public final void a(RealCall realCall, Response response) {
        FirebasePerfOkHttpClient.a(response, this.f32588b, this.f32590d, this.f32589c.a());
        this.f32587a.a(realCall, response);
    }

    @Override // okhttp3.Callback
    public final void b(RealCall realCall, IOException iOException) {
        Request request = realCall.f26291b;
        sg.c cVar = this.f32588b;
        if (request != null) {
            HttpUrl httpUrl = request.f26109a;
            if (httpUrl != null) {
                cVar.s(httpUrl.h().toString());
            }
            String str = request.f26110b;
            if (str != null) {
                cVar.d(str);
            }
        }
        cVar.g(this.f32590d);
        a0.a.s(this.f32589c, cVar, cVar);
        this.f32587a.b(realCall, iOException);
    }
}
