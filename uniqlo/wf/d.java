package wf;

import android.app.Application;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class d implements wr.a<Application> {

    /* renamed from: a, reason: collision with root package name */
    public final g f34214a;

    public d(g gVar) {
        this.f34214a = gVar;
    }

    @Override // wr.a
    public final Application get() {
        Application b9 = this.f34214a.b();
        if (b9 != null) {
            return b9;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable component method");
    }
}
