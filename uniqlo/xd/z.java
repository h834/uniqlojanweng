package xd;

import java.util.Iterator;
import xd.b;

/* compiled from: Iterators.java */
/* loaded from: classes2.dex */
public final class z extends b<Object> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Iterator f35532c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wd.k f35533d;

    public z(Iterator it, wd.k kVar) {
        this.f35532c = it;
        this.f35533d = kVar;
    }

    @Override // xd.b
    public final Object a() {
        Object next;
        do {
            Iterator it = this.f35532c;
            if (it.hasNext()) {
                next = it.next();
            } else {
                this.f35336a = b.EnumC0513b.DONE;
                return null;
            }
        } while (!this.f35533d.apply(next));
        return next;
    }
}
