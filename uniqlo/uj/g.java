package uj;

import java.util.Comparator;

/* compiled from: Comparisons.kt */
/* loaded from: classes2.dex */
public final class g<T> implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f32645a;

    public g(i iVar) {
        this.f32645a = iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t7, T t10) {
        int i10 = ((vj.a) t7).f33496a;
        this.f32645a.getClass();
        return bs.a.a(Integer.valueOf(i.x(i10)), Integer.valueOf(i.x(((vj.a) t10).f33496a)));
    }
}
