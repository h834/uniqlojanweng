package p9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardListViewModel.kt */
/* loaded from: classes.dex */
public final class w<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f27355a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n9.a f27356b;

    public w(n9.a aVar, t tVar) {
        this.f27355a = tVar;
        this.f27356b = aVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        h9.q qVar = this.f27355a.f27324p;
        n9.a aVar = this.f27356b;
        n9.c cVar = aVar.f24299a;
        String str = aVar.f24303e;
        Intrinsics.c(str);
        return qVar.e(cVar, str, true);
    }
}
