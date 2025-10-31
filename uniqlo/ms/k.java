package ms;

/* compiled from: MutablePropertyReference1.java */
/* loaded from: classes2.dex */
public abstract class k extends m implements ts.d {
    public k() {
    }

    @Override // ms.b
    public final ts.a b() {
        z.f23717a.getClass();
        return this;
    }

    @Override // ts.f
    public final void c() {
        ((ts.d) f()).c();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((l) this).c();
        throw null;
    }

    public k(Class cls, String str, String str2) {
        super(cls, str, str2);
    }
}
