package uf;

/* compiled from: FiamImageLoader_Factory.java */
/* loaded from: classes2.dex */
public final class g implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32518a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f32519b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f32518a = i10;
        this.f32519b = obj;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f32518a;
        Object obj = this.f32519b;
        switch (i10) {
            case 0:
                return new f((com.bumptech.glide.j) ((wr.a) obj).get());
            default:
                eg.i iVar = ((xf.j) obj).f35684a;
                a7.g.D(iVar);
                return iVar;
        }
    }
}
