package vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class b extends a0 {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IBinder f33345i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ td.p f33346p;

    public b(td.p pVar, IBinder iBinder) {
        this.f33346p = pVar;
        this.f33345i = iBinder;
    }

    @Override // vd.a0
    public final void b() {
        td.p pVar = this.f33346p;
        IInterface iInterface = (IInterface) ((d) pVar.f31666b).f33360i.a(this.f33345i);
        Object obj = pVar.f31666b;
        d dVar = (d) obj;
        dVar.f33365n = iInterface;
        dVar.f33354b.b("linkToDeath", new Object[0]);
        try {
            dVar.f33365n.asBinder().linkToDeath(dVar.f33362k, 0);
        } catch (RemoteException e10) {
            dVar.f33354b.a(e10, "linkToDeath failed", new Object[0]);
        }
        d dVar2 = (d) obj;
        dVar2.f33359g = false;
        Iterator it = dVar2.f33356d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((d) obj).f33356d.clear();
    }
}
