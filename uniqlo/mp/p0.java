package mp;

import java.util.logging.Level;
import java.util.logging.Logger;
import mp.n;

/* compiled from: ThreadLocalContextStorage.java */
/* loaded from: classes2.dex */
public final class p0 extends n.b {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f23542a = Logger.getLogger(p0.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<n> f23543b = new ThreadLocal<>();

    @Override // mp.n.b
    public final n a() {
        n nVar = f23543b.get();
        if (nVar == null) {
            return n.f23521b;
        }
        return nVar;
    }

    @Override // mp.n.b
    public final void b(n nVar, n nVar2) {
        if (a() != nVar) {
            f23542a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        n nVar3 = n.f23521b;
        ThreadLocal<n> threadLocal = f23543b;
        if (nVar2 != nVar3) {
            threadLocal.set(nVar2);
        } else {
            threadLocal.set(null);
        }
    }

    @Override // mp.n.b
    public final n c(n nVar) {
        n a10 = a();
        f23543b.set(nVar);
        return a10;
    }
}
