package ms;

/* compiled from: Reflection.java */
/* loaded from: classes2.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final a0 f23717a;

    /* renamed from: b, reason: collision with root package name */
    public static final ts.b[] f23718b;

    static {
        a0 a0Var = null;
        try {
            a0Var = (a0) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (a0Var == null) {
            a0Var = new a0();
        }
        f23717a = a0Var;
        f23718b = new ts.b[0];
    }

    public static d a(Class cls) {
        f23717a.getClass();
        return new d(cls);
    }
}
