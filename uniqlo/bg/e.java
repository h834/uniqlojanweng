package bg;

import android.app.Application;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class e implements wr.a<Application> {

    /* renamed from: a, reason: collision with root package name */
    public final t f6733a;

    public e(t tVar) {
        this.f6733a = tVar;
    }

    @Override // wr.a
    public final Application get() {
        Application a10 = this.f6733a.a();
        aj.t.v(a10);
        return a10;
    }
}
