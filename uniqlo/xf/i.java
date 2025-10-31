package xf;

import android.app.Application;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* compiled from: InflaterConfigModule_ProvidesDisplayMetricsFactory.java */
/* loaded from: classes2.dex */
public final class i implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final d f35682a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<Application> f35683b;

    public i(d dVar, wr.a<Application> aVar) {
        this.f35682a = dVar;
        this.f35683b = aVar;
    }

    @Override // wr.a
    public final Object get() {
        Application application = this.f35683b.get();
        this.f35682a.getClass();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) application.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }
}
