package mb;

import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import java.lang.reflect.Method;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f23155a;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f23156b;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f23157c;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f23158d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f23159e;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", Integer.TYPE);
        } catch (Exception unused) {
            method = null;
        }
        f23155a = method;
        try {
            method2 = WorkSource.class.getMethod("add", Integer.TYPE, String.class);
        } catch (Exception unused2) {
            method2 = null;
        }
        f23156b = method2;
        try {
            method3 = WorkSource.class.getMethod("size", new Class[0]);
        } catch (Exception unused3) {
            method3 = null;
        }
        f23157c = method3;
        try {
            WorkSource.class.getMethod("get", Integer.TYPE);
        } catch (Exception unused4) {
        }
        try {
            WorkSource.class.getMethod("getName", Integer.TYPE);
        } catch (Exception unused5) {
        }
        try {
            WorkSource.class.getMethod("createWorkChain", new Class[0]);
        } catch (Exception e10) {
            Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e10);
        }
        try {
            Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, String.class);
        } catch (Exception e11) {
            Log.w("WorkSourceUtil", "Missing WorkChain class", e11);
        }
        try {
            method4 = WorkSource.class.getMethod("isEmpty", new Class[0]);
            try {
                method4.setAccessible(true);
            } catch (Exception unused6) {
            }
        } catch (Exception unused7) {
            method4 = null;
        }
        f23158d = method4;
        f23159e = null;
    }
}
