package td;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes2.dex */
public final class n extends h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f31662b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f31663c;

    public n(p pVar, IBinder iBinder) {
        this.f31663c = pVar;
        this.f31662b = iBinder;
    }

    @Override // td.h
    public final void a() {
        e cVar;
        p pVar = this.f31663c;
        q qVar = (q) pVar.f31666b;
        int i10 = d.f31652a;
        IBinder iBinder = this.f31662b;
        if (iBinder == null) {
            cVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
            if (queryLocalInterface instanceof e) {
                cVar = (e) queryLocalInterface;
            } else {
                cVar = new c(iBinder);
            }
        }
        qVar.f31679m = cVar;
        Object obj = pVar.f31666b;
        q qVar2 = (q) obj;
        qVar2.f31669b.a("linkToDeath", new Object[0]);
        try {
            qVar2.f31679m.asBinder().linkToDeath(qVar2.f31676j, 0);
        } catch (RemoteException e10) {
            Object[] objArr = new Object[0];
            g gVar = qVar2.f31669b;
            gVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", g.b(gVar.f31653a, "linkToDeath failed", objArr), e10);
            }
        }
        q qVar3 = (q) obj;
        qVar3.f31674g = false;
        Iterator it = qVar3.f31671d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((q) obj).f31671d.clear();
    }
}
