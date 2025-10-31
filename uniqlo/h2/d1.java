package h2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: PlaylistTimeline.java */
/* loaded from: classes.dex */
public final class d1 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final int f15223f;

    /* renamed from: i, reason: collision with root package name */
    public final int f15224i;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f15225p;

    /* renamed from: q, reason: collision with root package name */
    public final int[] f15226q;

    /* renamed from: r, reason: collision with root package name */
    public final androidx.media3.common.t[] f15227r;

    /* renamed from: s, reason: collision with root package name */
    public final Object[] f15228s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<Object, Integer> f15229t;

    public d1(List list, t2.p pVar) {
        super(pVar);
        int size = list.size();
        this.f15225p = new int[size];
        this.f15226q = new int[size];
        this.f15227r = new androidx.media3.common.t[size];
        this.f15228s = new Object[size];
        this.f15229t = new HashMap<>();
        Iterator it = list.iterator();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            r0 r0Var = (r0) it.next();
            this.f15227r[i12] = r0Var.b();
            this.f15226q[i12] = i10;
            this.f15225p[i12] = i11;
            i10 += this.f15227r[i12].o();
            i11 += this.f15227r[i12].h();
            this.f15228s[i12] = r0Var.a();
            this.f15229t.put(this.f15228s[i12], Integer.valueOf(i12));
            i12++;
        }
        this.f15223f = i10;
        this.f15224i = i11;
    }

    @Override // androidx.media3.common.t
    public final int h() {
        return this.f15224i;
    }

    @Override // androidx.media3.common.t
    public final int o() {
        return this.f15223f;
    }
}
