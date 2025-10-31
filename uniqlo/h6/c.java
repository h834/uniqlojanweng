package h6;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import u5.t;
import yb.c1;
import yb.s5;

/* compiled from: LottieValueCallback.java */
/* loaded from: classes.dex */
public final class c implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15587a;

    /* renamed from: b, reason: collision with root package name */
    public Object f15588b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f15589c;

    public /* synthetic */ c(Serializable serializable, String str, Serializable serializable2) {
        this.f15587a = serializable;
        this.f15588b = str;
        this.f15589c = serializable2;
    }

    public static Method b(Class cls, String str, Class[] clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            if ((cls.getModifiers() & 1) == 0) {
                return b(cls.getSuperclass(), str, clsArr);
            }
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    public final Method a(Class cls) {
        Method b9;
        Class cls2;
        String str = (String) this.f15588b;
        if (str == null || ((b9 = b(cls, str, (Class[]) this.f15589c)) != null && (cls2 = (Class) this.f15587a) != null && !cls2.isAssignableFrom(b9.getReturnType()))) {
            return null;
        }
        return b9;
    }

    @Override // yb.c1
    public final void c(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        ((s5) this.f15589c).v(true, i10, th2, bArr, (String) this.f15587a, (List) this.f15588b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object obj, Object obj2) {
        b bVar = (b) this.f15587a;
        bVar.f15585a = obj;
        bVar.f15586b = obj2;
        return this.f15589c;
    }

    public final Object e(Object obj, Object... objArr) {
        Method a10 = a(obj.getClass());
        if (a10 != null) {
            try {
                return a10.invoke(obj, objArr);
            } catch (IllegalAccessException e10) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + a10);
                assertionError.initCause(e10);
                throw assertionError;
            }
        }
        throw new AssertionError("Method " + ((String) this.f15588b) + " not supported for object " + obj);
    }

    public final void f(Object obj, Object... objArr) {
        try {
            Method a10 = a(obj.getClass());
            if (a10 != null) {
                try {
                    a10.invoke(obj, objArr);
                } catch (IllegalAccessException unused) {
                }
            }
        } catch (InvocationTargetException e10) {
            Throwable targetException = e10.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public final Object g(Object obj, Object... objArr) {
        try {
            return e(obj, objArr);
        } catch (InvocationTargetException e10) {
            Throwable targetException = e10.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public /* synthetic */ c(s5 s5Var, String str, ArrayList arrayList) {
        this.f15587a = str;
        this.f15588b = arrayList;
        this.f15589c = s5Var;
    }

    public /* synthetic */ c(t tVar) {
        this.f15587a = new b();
        this.f15589c = null;
        this.f15589c = tVar;
    }
}
