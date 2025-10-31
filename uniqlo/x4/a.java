package x4;

import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: Trace.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static long f35131a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f35132b;

    public static boolean a() {
        boolean isEnabled;
        try {
            if (f35132b == null) {
                isEnabled = Trace.isEnabled();
                return isEnabled;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f35132b == null) {
                f35131a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f35132b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f35132b.invoke(null, Long.valueOf(f35131a))).booleanValue();
        } catch (Exception e10) {
            if (e10 instanceof InvocationTargetException) {
                Throwable cause = e10.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new RuntimeException(cause);
            }
            Log.v("Trace", "Unable to call isTagEnabled via reflection", e10);
            return false;
        }
    }
}
