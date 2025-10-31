package f2;

import ce.f;
import java.io.IOException;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* compiled from: OkHttpDataSource.java */
/* loaded from: classes.dex */
public final class a implements Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f13460a;

    public a(f fVar) {
        this.f13460a = fVar;
    }

    @Override // okhttp3.Callback
    public final void a(RealCall realCall, Response response) {
        this.f13460a.k(response);
    }

    @Override // okhttp3.Callback
    public final void b(RealCall realCall, IOException iOException) {
        this.f13460a.l(iOException);
    }
}
