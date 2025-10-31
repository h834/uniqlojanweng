package j1;

/* compiled from: SingleProcessDataStore.kt */
/* loaded from: classes.dex */
public final class b<T> extends a0<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f17547a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17548b;

    public b(T t7, int i10) {
        this.f17547a = t7;
        this.f17548b = i10;
    }

    public final void a() {
        int i10;
        boolean z10 = false;
        T t7 = this.f17547a;
        if (t7 != null) {
            i10 = t7.hashCode();
        } else {
            i10 = 0;
        }
        if (i10 == this.f17548b) {
            z10 = true;
        }
        if (z10) {
        } else {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.".toString());
        }
    }
}
