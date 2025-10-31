package wf;

import java.util.Map;
import uf.n;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class c implements wr.a<Map<String, wr.a<n>>> {

    /* renamed from: a, reason: collision with root package name */
    public final g f34213a;

    public c(g gVar) {
        this.f34213a = gVar;
    }

    @Override // wr.a
    public final Map<String, wr.a<n>> get() {
        Map<String, wr.a<n>> c10 = this.f34213a.c();
        if (c10 != null) {
            return c10;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable component method");
    }
}
