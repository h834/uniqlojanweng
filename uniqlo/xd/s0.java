package xd;

import java.util.Iterator;
import xd.b;

/* compiled from: Sets.java */
/* loaded from: classes2.dex */
public final class s0 extends b<Object> {

    /* renamed from: c, reason: collision with root package name */
    public final Iterator<Object> f35501c;

    /* renamed from: d, reason: collision with root package name */
    public final Iterator<Object> f35502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f35503e;

    public s0(t0 t0Var) {
        this.f35503e = t0Var;
        this.f35501c = t0Var.f35509a.iterator();
        this.f35502d = t0Var.f35510b.iterator();
    }

    @Override // xd.b
    public final Object a() {
        Object next;
        Iterator<Object> it = this.f35501c;
        if (it.hasNext()) {
            return it.next();
        }
        do {
            Iterator<Object> it2 = this.f35502d;
            if (it2.hasNext()) {
                next = it2.next();
            } else {
                this.f35336a = b.EnumC0513b.DONE;
                return null;
            }
        } while (this.f35503e.f35509a.contains(next));
        return next;
    }
}
