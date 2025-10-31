package mp;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: Context.java */
/* loaded from: classes2.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f23520a = Logger.getLogger(n.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final n f23521b = new n();

    /* compiled from: Context.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final b f23522a;

        static {
            b p0Var;
            AtomicReference atomicReference = new AtomicReference();
            try {
                p0Var = (b) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(b.class).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException e10) {
                atomicReference.set(e10);
                p0Var = new p0();
            } catch (Exception e11) {
                throw new RuntimeException("Storage override failed to initialize", e11);
            }
            f23522a = p0Var;
            Throwable th2 = (Throwable) atomicReference.get();
            if (th2 != null) {
                n.f23520a.log(Level.FINE, "Storage override doesn't exist. Using default", th2);
            }
        }
    }

    /* compiled from: Context.java */
    /* loaded from: classes2.dex */
    public static abstract class b {
        public abstract n a();

        public abstract void b(n nVar, n nVar2);

        public abstract n c(n nVar);
    }

    public static n b() {
        n a10 = a.f23522a.a();
        if (a10 == null) {
            return f23521b;
        }
        return a10;
    }

    public final n a() {
        n c10 = a.f23522a.c(this);
        if (c10 == null) {
            return f23521b;
        }
        return c10;
    }

    public final void c(n nVar) {
        if (nVar != null) {
            a.f23522a.b(this, nVar);
            return;
        }
        throw new NullPointerException("toAttach");
    }
}
