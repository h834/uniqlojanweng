package sf;

import ag.m;
import android.app.Activity;
import android.view.View;
import mp.t;
import qf.p;

/* compiled from: FirebaseInAppMessagingDisplay.java */
/* loaded from: classes2.dex */
public final class b implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f30774a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f30775b;

    public b(a aVar, Activity activity) {
        this.f30775b = aVar;
        this.f30774a = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a aVar = this.f30775b;
        p pVar = aVar.f30768s;
        if (pVar != null) {
            ((m) pVar).f(p.a.CLICK);
        }
        t.x("Dismissing fiam");
        aVar.a(this.f30774a);
        aVar.f30767r = null;
        aVar.f30768s = null;
    }
}
