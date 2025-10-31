package gs;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformImplementations.kt */
/* loaded from: classes2.dex */
public class a {

    /* compiled from: PlatformImplementations.kt */
    @Metadata
    /* renamed from: gs.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0204a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0204a f14985a = new C0204a();

        /* renamed from: b, reason: collision with root package name */
        public static final Method f14986b;

        /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.a(r5, java.lang.Throwable.class) != false) goto L14;
         */
        static {
            Method method;
            boolean z10;
            Method[] methods = Throwable.class.getMethods();
            Intrinsics.c(methods);
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                Class<?> cls = null;
                if (i10 >= length) {
                    break;
                }
                Method method2 = methods[i10];
                if (Intrinsics.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                    Intrinsics.checkNotNullParameter(parameterTypes, "<this>");
                    z10 = true;
                    if (parameterTypes.length == 1) {
                        cls = parameterTypes[0];
                    }
                }
                z10 = false;
                if (z10) {
                    method = method2;
                    break;
                }
                i10++;
            }
            f14986b = method;
            int length2 = methods.length;
            for (int i11 = 0; i11 < length2 && !Intrinsics.a(methods[i11].getName(), "getSuppressed"); i11++) {
            }
        }
    }

    public void a(@NotNull Throwable cause, @NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Method method = C0204a.f14986b;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }
}
