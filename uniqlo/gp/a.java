package gp;

import androidx.recyclerview.widget.m;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: DiffCallback.java */
/* loaded from: classes2.dex */
public final class a extends m.b {

    /* renamed from: a, reason: collision with root package name */
    public final int f14948a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14949b;

    /* renamed from: c, reason: collision with root package name */
    public final Collection<? extends d> f14950c;

    /* renamed from: d, reason: collision with root package name */
    public final Collection<? extends d> f14951d;

    public a(ArrayList arrayList, Collection collection) {
        this.f14948a = g.b(arrayList);
        this.f14949b = g.b(collection);
        this.f14950c = arrayList;
        this.f14951d = collection;
    }

    @Override // androidx.recyclerview.widget.m.b
    public final boolean a(int i10, int i11) {
        return g.a(i11, this.f14951d).s(g.a(i10, this.f14950c));
    }

    @Override // androidx.recyclerview.widget.m.b
    public final Object b(int i10, int i11) {
        return g.a(i10, this.f14950c).o(g.a(i11, this.f14951d));
    }
}
