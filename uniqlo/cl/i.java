package cl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewWebLoginUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7508a;

    public i(b bVar) {
        this.f7508a = bVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        zm.a it = (zm.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (57 > it.h) {
            ir.k k02 = this.f7508a.f7479n.k0();
            c cVar = c.f7500a;
            k02.getClass();
            ir.n nVar = new ir.n(k02, cVar);
            Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
            return nVar;
        }
        return wq.p.f(Boolean.FALSE);
    }
}
