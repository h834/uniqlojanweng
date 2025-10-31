package ws;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final /* synthetic */ class v1 extends ms.i implements ls.n<t1, Object, Object, Object> {

    /* renamed from: q, reason: collision with root package name */
    public static final v1 f35003q = new v1();

    public v1() {
        super(3, t1.class, "onAwaitInternalProcessResFunc", "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // ls.n
    public final Object a(t1 t1Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t1.f34974a;
        t1Var.getClass();
        if (!(obj2 instanceof w)) {
            return obj2;
        }
        throw ((w) obj2).f35005a;
    }
}
