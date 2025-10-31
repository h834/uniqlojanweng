package np;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: ReflectionLongAdderCounter.java */
/* loaded from: classes2.dex */
public final class l2 implements o1 {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f24989b = Logger.getLogger(l2.class.getName());

    /* renamed from: c, reason: collision with root package name */
    public static final Constructor<?> f24990c;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f24991d;

    /* renamed from: e, reason: collision with root package name */
    public static final RuntimeException f24992e;

    /* renamed from: f, reason: collision with root package name */
    public static final Object[] f24993f;

    /* renamed from: a, reason: collision with root package name */
    public final Object f24994a;

    static {
        Method method;
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method = cls.getMethod("add", Long.TYPE);
            try {
                cls.getMethod("sum", new Class[0]);
                Constructor<?>[] constructors = cls.getConstructors();
                int length = constructors.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        constructor = constructors[i10];
                        if (constructor.getParameterTypes().length == 0) {
                            break;
                        } else {
                            i10++;
                        }
                    } else {
                        constructor = null;
                        break;
                    }
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
                f24989b.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
                constructor = null;
                if (th != null) {
                }
                f24990c = null;
                f24991d = null;
                f24992e = new RuntimeException(th);
                f24993f = new Object[]{1L};
            }
        } catch (Throwable th3) {
            th = th3;
            method = null;
        }
        if (th != null && constructor != null) {
            f24990c = constructor;
            f24991d = method;
            f24992e = null;
        } else {
            f24990c = null;
            f24991d = null;
            f24992e = new RuntimeException(th);
        }
        f24993f = new Object[]{1L};
    }

    public l2() {
        RuntimeException runtimeException = f24992e;
        if (runtimeException == null) {
            try {
                this.f24994a = f24990c.newInstance(new Object[0]);
                return;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException(e12);
            }
        }
        throw runtimeException;
    }

    @Override // np.o1
    public final void b() {
        try {
            f24991d.invoke(this.f24994a, f24993f);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
