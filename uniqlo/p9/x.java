package p9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardListViewModel.kt */
/* loaded from: classes.dex */
public final class x<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f27357a;

    public x(t tVar) {
        this.f27357a = tVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        t tVar = this.f27357a;
        tVar.getClass();
        tVar.s(new y9.b(g9.b.w(it), 13));
    }
}
