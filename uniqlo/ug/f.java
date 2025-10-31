package ug;

import com.google.firebase.perf.util.k;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* compiled from: InstrumentApacheHttpResponseHandler.java */
/* loaded from: classes2.dex */
public final class f<T> implements ResponseHandler<T> {

    /* renamed from: a, reason: collision with root package name */
    public final ResponseHandler<? extends T> f32584a;

    /* renamed from: b, reason: collision with root package name */
    public final k f32585b;

    /* renamed from: c, reason: collision with root package name */
    public final sg.c f32586c;

    public f(ResponseHandler<? extends T> responseHandler, k kVar, sg.c cVar) {
        this.f32584a = responseHandler;
        this.f32585b = kVar;
        this.f32586c = cVar;
    }

    @Override // org.apache.http.client.ResponseHandler
    public final T handleResponse(HttpResponse httpResponse) {
        this.f32586c.o(this.f32585b.a());
        this.f32586c.e(httpResponse.getStatusLine().getStatusCode());
        Long a10 = h.a(httpResponse);
        if (a10 != null) {
            this.f32586c.k(a10.longValue());
        }
        String b9 = h.b(httpResponse);
        if (b9 != null) {
            this.f32586c.h(b9);
        }
        this.f32586c.b();
        return this.f32584a.handleResponse(httpResponse);
    }
}
