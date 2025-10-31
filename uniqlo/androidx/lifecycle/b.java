package androidx.lifecycle;

import androidx.lifecycle.k;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ClassesInfoCache.java */
@Deprecated
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static final b f3693c = new b();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f3694a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f3695b = new HashMap();

    /* compiled from: ClassesInfoCache.java */
    @Deprecated
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final HashMap f3696a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        public final Map<C0033b, k.a> f3697b;

        public a(HashMap hashMap) {
            this.f3697b = hashMap;
            for (Map.Entry entry : hashMap.entrySet()) {
                k.a aVar = (k.a) entry.getValue();
                List list = (List) this.f3696a.get(aVar);
                if (list == null) {
                    list = new ArrayList();
                    this.f3696a.put(aVar, list);
                }
                list.add((C0033b) entry.getKey());
            }
        }

        public static void a(List<C0033b> list, r rVar, k.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    C0033b c0033b = list.get(size);
                    c0033b.getClass();
                    try {
                        int i10 = c0033b.f3698a;
                        Method method = c0033b.f3699b;
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    method.invoke(obj, rVar, aVar);
                                }
                            } else {
                                method.invoke(obj, rVar);
                            }
                        } else {
                            method.invoke(obj, new Object[0]);
                        }
                    } catch (IllegalAccessException e10) {
                        throw new RuntimeException(e10);
                    } catch (InvocationTargetException e11) {
                        throw new RuntimeException("Failed to call observer method", e11.getCause());
                    }
                }
            }
        }
    }

    /* compiled from: ClassesInfoCache.java */
    @Deprecated
    /* renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0033b {

        /* renamed from: a, reason: collision with root package name */
        public final int f3698a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f3699b;

        public C0033b(int i10, Method method) {
            this.f3698a = i10;
            this.f3699b = method;
            method.setAccessible(true);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0033b)) {
                return false;
            }
            C0033b c0033b = (C0033b) obj;
            if (this.f3698a == c0033b.f3698a && this.f3699b.getName().equals(c0033b.f3699b.getName())) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f3699b.getName().hashCode() + (this.f3698a * 31);
        }
    }

    public static void c(HashMap hashMap, C0033b c0033b, k.a aVar, Class cls) {
        k.a aVar2 = (k.a) hashMap.get(c0033b);
        if (aVar2 != null && aVar != aVar2) {
            throw new IllegalArgumentException("Method " + c0033b.f3699b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
        }
        if (aVar2 == null) {
            hashMap.put(c0033b, aVar);
        }
    }

    public final a a(Class<?> cls, Method[] methodArr) {
        int i10;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null) {
            hashMap.putAll(b(superclass).f3697b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0033b, k.a> entry : b(cls2).f3697b.entrySet()) {
                c(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e10) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
            }
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            z zVar = (z) method.getAnnotation(z.class);
            if (zVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (r.class.isAssignableFrom(parameterTypes[0])) {
                        i10 = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i10 = 0;
                }
                k.a value = zVar.value();
                if (parameterTypes.length > 1) {
                    if (k.a.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == k.a.ON_ANY) {
                            i10 = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (parameterTypes.length <= 2) {
                    c(hashMap, new C0033b(i10, method), value, cls);
                    z10 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        a aVar = new a(hashMap);
        this.f3694a.put(cls, aVar);
        this.f3695b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    public final a b(Class<?> cls) {
        a aVar = (a) this.f3694a.get(cls);
        if (aVar != null) {
            return aVar;
        }
        return a(cls, null);
    }
}
