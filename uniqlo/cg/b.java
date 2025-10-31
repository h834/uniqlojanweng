package cg;

import ag.j0;
import aj.t;
import android.app.Application;

/* compiled from: AnalyticsEventsModule_ProvidesAnalyticsEventsManagerFactory.java */
/* loaded from: classes2.dex */
public final class b implements rf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7387a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f7388b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7389c;

    public /* synthetic */ b(Object obj, wr.a aVar, int i10) {
        this.f7387a = i10;
        this.f7389c = obj;
        this.f7388b = aVar;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f7387a;
        wr.a aVar = this.f7388b;
        Object obj = this.f7389c;
        switch (i10) {
            case 0:
                je.a aVar2 = (je.a) aVar.get();
                ((t) obj).getClass();
                return new ag.b(aVar2);
            default:
                Application application = (Application) aVar.get();
                ((rg.b) obj).getClass();
                return new j0(application, "fiam_impressions_store_file");
        }
    }
}
