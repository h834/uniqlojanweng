package cl;

import gk.o;
import kotlin.jvm.internal.Intrinsics;
import q8.b;

/* compiled from: NewWebLoginUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7507a;

    public h(b bVar) {
        this.f7507a = bVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        o.a d5 = gk.p.d(it, o.a.DEFAULT);
        o.c cVar = o.c.UNDEFINED;
        o.a aVar = o.a.EC_TOKEN_EXPIRED;
        b bVar = this.f7507a;
        if (d5 == aVar) {
            xq.b m4 = bVar.f7475j.a().c(b.a.a(bVar.h, false, 2)).m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, bVar.f14805f);
            cVar = o.c.RE_LOGIN;
        }
        bVar.C5(new gk.o(it, null, d5, null, cVar, 10));
    }
}
