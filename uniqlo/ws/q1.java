package ws;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public class q1 extends t1 {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f34967c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(o1 o1Var) {
        super(true);
        r rVar;
        r rVar2;
        boolean z10 = true;
        I(o1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t1.f34975b;
        q qVar = (q) atomicReferenceFieldUpdater.get(this);
        if (qVar instanceof r) {
            rVar = (r) qVar;
        } else {
            rVar = null;
        }
        if (rVar != null) {
            t1 m4 = rVar.m();
            while (!m4.C()) {
                q qVar2 = (q) atomicReferenceFieldUpdater.get(m4);
                if (qVar2 instanceof r) {
                    rVar2 = (r) qVar2;
                } else {
                    rVar2 = null;
                }
                if (rVar2 != null) {
                    m4 = rVar2.m();
                }
            }
            this.f34967c = z10;
        }
        z10 = false;
        this.f34967c = z10;
    }

    @Override // ws.t1
    public final boolean C() {
        return this.f34967c;
    }

    @Override // ws.t1
    public final boolean D() {
        return true;
    }
}
