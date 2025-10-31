package cl;

import an.o1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;

/* compiled from: NewWebLoginUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7505a;

    public f(b bVar) {
        this.f7505a = bVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        wq.d dVar;
        wq.d dVar2;
        hl.b it = (hl.b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a("Login result : " + it, new Object[0]);
        boolean z10 = it.f15967c;
        b bVar = this.f7505a;
        if (z10) {
            bVar.h.l(true);
            bVar.f7488x.c(o1.f1589a);
        }
        bVar.f7487w.c(o1.f1589a);
        bVar.E5();
        bVar.H5(new j(bVar), false);
        q8.b bVar2 = bVar.h;
        dr.a c10 = bVar2.y().c(bVar2.i(it.f15965a));
        String str = it.f15968d;
        if (o0.f(str) && Intrinsics.a(str, "merged")) {
            dVar = bVar2.d();
        } else {
            dVar = dr.f.f12276a;
            Intrinsics.c(dVar);
        }
        dr.a c11 = c10.c(dVar);
        if (o0.f(str) && Intrinsics.a(str, "merged")) {
            dVar2 = bVar2.z();
        } else {
            dVar2 = dr.f.f12276a;
            Intrinsics.c(dVar2);
        }
        return c11.c(dVar2).c(bVar2.r(true)).c(bVar2.l(it.f15967c)).c(bVar2.g(it.f15966b));
    }
}
