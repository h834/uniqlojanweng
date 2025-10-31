package androidx.fragment.app;

import androidx.fragment.app.Fragment;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Fragment.java */
/* loaded from: classes.dex */
public final class q extends Fragment.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q.a f3537a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3538b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g.a f3539c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f.b f3540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fragment f3541e;

    public q(dp.b bVar, Fragment.c cVar, AtomicReference atomicReference, g.a aVar, f.b bVar2) {
        this.f3541e = bVar;
        this.f3537a = cVar;
        this.f3538b = atomicReference;
        this.f3539c = aVar;
        this.f3540d = bVar2;
    }

    @Override // androidx.fragment.app.Fragment.e
    public final void a() {
        StringBuilder sb2 = new StringBuilder("fragment_");
        Fragment fragment = this.f3541e;
        sb2.append(fragment.f3301f);
        sb2.append("_rq#");
        sb2.append(fragment.f3295b0.getAndIncrement());
        this.f3538b.set(((f.g) this.f3537a.apply(null)).c(sb2.toString(), fragment, this.f3539c, this.f3540d));
    }
}
