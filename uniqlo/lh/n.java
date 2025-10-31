package lh;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import jh.s;

/* compiled from: ReflectionAccessFilterHelper.java */
/* loaded from: classes2.dex */
public final class n {

    /* compiled from: ReflectionAccessFilterHelper.java */
    /* loaded from: classes2.dex */
    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f22490a;

        /* compiled from: ReflectionAccessFilterHelper.java */
        /* renamed from: lh.n$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0294a extends a {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Method f22491b;

            public C0294a(Method method) {
                this.f22491b = method;
            }

            @Override // lh.n.a
            public final boolean a(Object obj, AccessibleObject accessibleObject) {
                try {
                    return ((Boolean) this.f22491b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e10) {
                    throw new RuntimeException("Failed invoking canAccess", e10);
                }
            }
        }

        /* compiled from: ReflectionAccessFilterHelper.java */
        /* loaded from: classes2.dex */
        public class b extends a {
            @Override // lh.n.a
            public final boolean a(Object obj, AccessibleObject accessibleObject) {
                return true;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
        static {
            boolean z10;
            a c0294a;
            if (j.f22464a >= 9) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                try {
                    c0294a = new C0294a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                }
                if (c0294a == null) {
                    c0294a = new b();
                }
                f22490a = c0294a;
            }
            c0294a = null;
            if (c0294a == null) {
            }
            f22490a = c0294a;
        }

        public abstract boolean a(Object obj, AccessibleObject accessibleObject);
    }

    public static s.a a(List<jh.s> list, Class<?> cls) {
        Iterator<jh.s> it = list.iterator();
        while (it.hasNext()) {
            s.a a10 = it.next().a();
            if (a10 != s.a.INDECISIVE) {
                return a10;
            }
        }
        return s.a.ALLOW;
    }
}
