package gq;

import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import qq.g;

/* compiled from: ListCompositeDisposable.java */
/* loaded from: classes2.dex */
public final class d implements dq.b, a {

    /* renamed from: a, reason: collision with root package name */
    public LinkedList f14979a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f14980b;

    @Override // gq.a
    public final boolean a(dq.b bVar) {
        if (!this.f14980b) {
            synchronized (this) {
                if (!this.f14980b) {
                    LinkedList linkedList = this.f14979a;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.f14979a = linkedList;
                    }
                    linkedList.add(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // gq.a
    public final boolean b(dq.b bVar) {
        if (c(bVar)) {
            ((g) bVar).dispose();
            return true;
        }
        return false;
    }

    @Override // gq.a
    public final boolean c(dq.b bVar) {
        if (bVar != null) {
            if (this.f14980b) {
                return false;
            }
            synchronized (this) {
                if (this.f14980b) {
                    return false;
                }
                LinkedList linkedList = this.f14979a;
                if (linkedList != null && linkedList.remove(bVar)) {
                    return true;
                }
                return false;
            }
        }
        throw new NullPointerException("Disposable item is null");
    }

    @Override // dq.b
    public final void dispose() {
        if (this.f14980b) {
            return;
        }
        synchronized (this) {
            if (this.f14980b) {
                return;
            }
            this.f14980b = true;
            LinkedList linkedList = this.f14979a;
            ArrayList arrayList = null;
            this.f14979a = null;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    try {
                        ((dq.b) it.next()).dispose();
                    } catch (Throwable th2) {
                        a7.g.P(th2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th2);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() == 1) {
                        throw tq.e.c((Throwable) arrayList.get(0));
                    }
                    throw new CompositeException(arrayList);
                }
            }
        }
    }
}
