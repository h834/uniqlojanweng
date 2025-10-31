package xm;

import an.o1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WebViewModel.kt */
/* loaded from: classes2.dex */
public final class o<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f36249a;

    public o(m mVar) {
        this.f36249a = mVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        o1 it = (o1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        m mVar = this.f36249a;
        dr.p l10 = mVar.f36245x.H(true, true, false).l();
        cr.f fVar = new cr.f(new l7.b(mVar, 17));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, mVar.f29715i);
    }
}
