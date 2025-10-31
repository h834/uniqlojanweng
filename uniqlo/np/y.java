package np;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ConnectivityStateManager.java */
/* loaded from: classes2.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList<a> f25393a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public volatile mp.l f25394b = mp.l.IDLE;

    /* compiled from: ConnectivityStateManager.java */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    public final void a(mp.l lVar) {
        aj.t.t(lVar, "newState");
        if (this.f25394b != lVar && this.f25394b != mp.l.SHUTDOWN) {
            this.f25394b = lVar;
            if (this.f25393a.isEmpty()) {
                return;
            }
            ArrayList<a> arrayList = this.f25393a;
            this.f25393a = new ArrayList<>();
            Iterator<a> it = arrayList.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw null;
            }
        }
    }
}
