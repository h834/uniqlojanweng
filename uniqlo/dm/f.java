package dm;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSearchUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f12021a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12022b;

    public f(h hVar, String str) {
        this.f12021a = hVar;
        this.f12022b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        zm.a remoteConfig = (zm.a) obj;
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        h hVar = this.f12021a;
        wq.p<em.e> x10 = hVar.f12024g.x(this.f12022b, remoteConfig.u, remoteConfig.f39070w, remoteConfig.f39069v);
        c cVar = c.f12017a;
        x10.getClass();
        return new ir.s(new ir.d(new ir.n(x10, cVar), new e(hVar)), mp.t.f23582v);
    }
}
