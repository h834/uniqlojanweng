package xd;

import java.util.Iterator;
import xd.b;

/* compiled from: Sets.java */
/* loaded from: classes2.dex */
public final class u0 extends b<Object> {

    /* renamed from: c, reason: collision with root package name */
    public final Iterator<Object> f35520c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f35521d;

    public u0(v0 v0Var) {
        this.f35521d = v0Var;
        this.f35520c = v0Var.f35524a.iterator();
    }

    @Override // xd.b
    public final Object a() {
        Object next;
        do {
            Iterator<Object> it = this.f35520c;
            if (it.hasNext()) {
                next = it.next();
            } else {
                this.f35336a = b.EnumC0513b.DONE;
                return null;
            }
        } while (!this.f35521d.f35525b.contains(next));
        return next;
    }
}
