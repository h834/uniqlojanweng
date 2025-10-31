package zq;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import kr.l;

/* compiled from: ListCompositeDisposable.java */
/* loaded from: classes2.dex */
public final class d implements xq.b, xq.c {

    /* renamed from: a, reason: collision with root package name */
    public LinkedList f39222a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f39223b;

    @Override // xq.c
    public final boolean a(xq.b bVar) {
        Objects.requireNonNull(bVar, "Disposable item is null");
        if (this.f39223b) {
            return false;
        }
        synchronized (this) {
            if (this.f39223b) {
                return false;
            }
            LinkedList linkedList = this.f39222a;
            if (linkedList != null && linkedList.remove(bVar)) {
                return true;
            }
            return false;
        }
    }

    @Override // xq.c
    public final boolean b(xq.b bVar) {
        if (!this.f39223b) {
            synchronized (this) {
                if (!this.f39223b) {
                    LinkedList linkedList = this.f39222a;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.f39222a = linkedList;
                    }
                    linkedList.add(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // xq.c
    public final boolean c(xq.b bVar) {
        if (a(bVar)) {
            ((l) bVar).dispose();
            return true;
        }
        return false;
    }

    @Override // xq.b
    public final void dispose() {
        if (this.f39223b) {
            return;
        }
        synchronized (this) {
            if (this.f39223b) {
                return;
            }
            this.f39223b = true;
            LinkedList linkedList = this.f39222a;
            ArrayList arrayList = null;
            this.f39222a = null;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    try {
                        ((xq.b) it.next()).dispose();
                    } catch (Throwable th2) {
                        fe.b.o(th2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th2);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() == 1) {
                        throw nr.e.c((Throwable) arrayList.get(0));
                    }
                    throw new CompositeException(arrayList);
                }
            }
        }
    }
}
