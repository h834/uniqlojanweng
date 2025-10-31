package h1;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: WeakListener.java */
/* loaded from: classes.dex */
public final class y<T> extends WeakReference<v> {

    /* renamed from: a, reason: collision with root package name */
    public final t<T> f15105a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15106b;

    /* renamed from: c, reason: collision with root package name */
    public T f15107c;

    public y(v vVar, int i10, t<T> tVar, ReferenceQueue<v> referenceQueue) {
        super(vVar, referenceQueue);
        this.f15106b = i10;
        this.f15105a = tVar;
    }

    public final boolean a() {
        boolean z10;
        T t7 = this.f15107c;
        if (t7 != null) {
            this.f15105a.c(t7);
            z10 = true;
        } else {
            z10 = false;
        }
        this.f15107c = null;
        return z10;
    }
}
