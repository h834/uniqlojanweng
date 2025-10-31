package qo;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class a2<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ em.c f28635a;

    public a2(em.c cVar) {
        this.f28635a = cVar;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        return ((em.b) obj).getFilterTypes().contains(this.f28635a);
    }
}
