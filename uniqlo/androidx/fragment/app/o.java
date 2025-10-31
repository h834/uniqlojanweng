package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Fragment.java */
/* loaded from: classes.dex */
public final class o extends f.c<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3516a;

    public o(AtomicReference atomicReference) {
        this.f3516a = atomicReference;
    }

    @Override // f.c
    public final void a(Object obj) {
        f.c cVar = (f.c) this.f3516a.get();
        if (cVar != null) {
            cVar.a(obj);
            return;
        }
        throw new IllegalStateException("Operation cannot be started before fragment is in created state");
    }
}
