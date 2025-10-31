package bt;

import yr.h;

/* compiled from: StackTraceRecovery.kt */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7009a = 0;

    static {
        Object a10;
        Object a11;
        Exception exc = new Exception();
        String simpleName = a.a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            h.a aVar = yr.h.f37737b;
            a10 = es.a.class.getCanonicalName();
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            a10 = yr.i.a(th2);
        }
        if (yr.h.a(a10) != null) {
            a10 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            a11 = x.class.getCanonicalName();
        } catch (Throwable th3) {
            h.a aVar3 = yr.h.f37737b;
            a11 = yr.i.a(th3);
        }
        if (yr.h.a(a11) != null) {
            a11 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
