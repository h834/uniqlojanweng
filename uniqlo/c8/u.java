package c8;

/* compiled from: FavoritesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class u<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7290a;

    public u(int i10) {
        this.f7290a = i10;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == this.f7290a) {
            return true;
        }
        return false;
    }
}
