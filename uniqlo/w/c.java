package w;

import java.util.Map;

/* compiled from: ArraySet.java */
/* loaded from: classes.dex */
public final class c extends g<Object, Object> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f33663d;

    public c(d dVar) {
        this.f33663d = dVar;
    }

    @Override // w.g
    public final void a() {
        this.f33663d.clear();
    }

    @Override // w.g
    public final Object b(int i10, int i11) {
        return this.f33663d.f33671b[i10];
    }

    @Override // w.g
    public final Map<Object, Object> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // w.g
    public final int d() {
        return this.f33663d.f33672c;
    }

    @Override // w.g
    public final int e(Object obj) {
        return this.f33663d.indexOf(obj);
    }

    @Override // w.g
    public final int f(Object obj) {
        return this.f33663d.indexOf(obj);
    }

    @Override // w.g
    public final void g(Object obj, Object obj2) {
        this.f33663d.add(obj);
    }

    @Override // w.g
    public final void h(int i10) {
        this.f33663d.l(i10);
    }

    @Override // w.g
    public final Object i(int i10, Object obj) {
        throw new UnsupportedOperationException("not a map");
    }
}
