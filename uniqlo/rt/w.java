package rt;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

/* compiled from: Platform.java */
/* loaded from: classes2.dex */
public class w {

    /* renamed from: c, reason: collision with root package name */
    public static final w f30172c;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f30173a = true;

    /* renamed from: b, reason: collision with root package name */
    public final Constructor<MethodHandles.Lookup> f30174b;

    /* compiled from: Platform.java */
    /* loaded from: classes2.dex */
    public static final class a extends w {

        /* compiled from: Platform.java */
        /* renamed from: rt.w$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class ExecutorC0420a implements Executor {

            /* renamed from: a, reason: collision with root package name */
            public final Handler f30175a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f30175a.post(runnable);
            }
        }

        @Override // rt.w
        public final Executor a() {
            return new ExecutorC0420a();
        }

        @Override // rt.w
        public final Object b(Method method, Class<?> cls, Object obj, Object... objArr) {
            return super.b(method, cls, obj, objArr);
        }
    }

    static {
        w wVar;
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            wVar = new a();
        } else {
            wVar = new w();
        }
        f30172c = wVar;
    }

    public w() {
        Constructor<MethodHandles.Lookup> constructor;
        try {
            constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            try {
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        } catch (NoClassDefFoundError | NoSuchMethodException unused2) {
            constructor = null;
        }
        this.f30174b = constructor;
    }

    public Executor a() {
        return null;
    }

    public Object b(Method method, Class<?> cls, Object obj, Object... objArr) {
        MethodHandles.Lookup lookup;
        Constructor<MethodHandles.Lookup> constructor = this.f30174b;
        if (constructor != null) {
            lookup = constructor.newInstance(cls, -1);
        } else {
            lookup = MethodHandles.lookup();
        }
        return lookup.unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }
}
