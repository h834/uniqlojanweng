package uf;

import android.app.Application;

/* compiled from: BindingWrapperFactory_Factory.java */
/* loaded from: classes2.dex */
public final class b implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32506a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f32507b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f32506a = i10;
        this.f32507b = obj;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f32506a;
        Object obj = this.f32507b;
        switch (i10) {
            case 0:
                return new a((Application) ((wr.a) obj).get());
            case 1:
                qf.o oVar = ((xf.c) obj).f35668a;
                a7.g.D(oVar);
                return oVar;
            default:
                n nVar = ((xf.j) obj).f35685b;
                a7.g.D(nVar);
                return nVar;
        }
    }
}
