package od;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class u extends o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f25800b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f25801c;

    public u(w wVar, IBinder iBinder) {
        this.f25801c = wVar;
        this.f25800b = iBinder;
    }

    @Override // od.o
    public final void a() {
        h fVar;
        w wVar = this.f25801c;
        x xVar = wVar.f25803a;
        int i10 = g.f25782a;
        IBinder iBinder = this.f25800b;
        if (iBinder == null) {
            fVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
            if (queryLocalInterface instanceof h) {
                fVar = (h) queryLocalInterface;
            } else {
                fVar = new f(iBinder);
            }
        }
        xVar.f25816m = fVar;
        x xVar2 = wVar.f25803a;
        xVar2.f25806b.c("linkToDeath", new Object[0]);
        try {
            xVar2.f25816m.asBinder().linkToDeath(xVar2.f25813j, 0);
        } catch (RemoteException e10) {
            xVar2.f25806b.b(e10, "linkToDeath failed", new Object[0]);
        }
        xVar2.f25811g = false;
        Iterator it = xVar2.f25808d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        xVar2.f25808d.clear();
    }
}
