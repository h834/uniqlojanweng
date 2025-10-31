package qo;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class a0<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ em.c f28632a;

    public a0(em.c cVar) {
        this.f28632a = cVar;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        return ((em.b) obj).getFilterTypes().contains(this.f28632a);
    }
}
