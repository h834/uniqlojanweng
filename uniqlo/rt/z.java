package rt;

import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: Response.java */
/* loaded from: classes2.dex */
public final class z<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Response f30223a;

    /* renamed from: b, reason: collision with root package name */
    public final T f30224b;

    /* renamed from: c, reason: collision with root package name */
    public final ResponseBody f30225c;

    public z(Response response, T t7, ResponseBody responseBody) {
        this.f30223a = response;
        this.f30224b = t7;
        this.f30225c = responseBody;
    }

    public final boolean a() {
        return this.f30223a.C();
    }

    public final String toString() {
        return this.f30223a.toString();
    }
}
