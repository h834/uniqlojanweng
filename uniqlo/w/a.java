package w;

import java.util.Map;

/* compiled from: ArrayMap.java */
/* loaded from: classes.dex */
public final class a extends g<Object, Object> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f33661d;

    public a(b bVar) {
        this.f33661d = bVar;
    }

    @Override // w.g
    public final void a() {
        this.f33661d.clear();
    }

    @Override // w.g
    public final Object b(int i10, int i11) {
        return this.f33661d.f33699b[(i10 << 1) + i11];
    }

    @Override // w.g
    public final Map<Object, Object> c() {
        return this.f33661d;
    }

    @Override // w.g
    public final int d() {
        return this.f33661d.f33700c;
    }

    @Override // w.g
    public final int e(Object obj) {
        return this.f33661d.g(obj);
    }

    @Override // w.g
    public final int f(Object obj) {
        return this.f33661d.j(obj);
    }

    @Override // w.g
    public final void g(Object obj, Object obj2) {
        this.f33661d.put(obj, obj2);
    }

    @Override // w.g
    public final void h(int i10) {
        this.f33661d.m(i10);
    }

    @Override // w.g
    public final Object i(int i10, Object obj) {
        return this.f33661d.n(i10, obj);
    }
}
