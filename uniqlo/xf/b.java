package xf;

import android.app.Application;
import android.view.LayoutInflater;

/* compiled from: ApplicationModule_ProvidesApplicationFactory.java */
/* loaded from: classes2.dex */
public final class b implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35666a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f35667b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f35666a = i10;
        this.f35667b = obj;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f35666a;
        Object obj = this.f35667b;
        switch (i10) {
            case 0:
                Application application = ((a) obj).f35665a;
                a7.g.D(application);
                return application;
            default:
                LayoutInflater layoutInflater = (LayoutInflater) ((j) obj).f35686c.getSystemService("layout_inflater");
                a7.g.D(layoutInflater);
                return layoutInflater;
        }
    }
}
