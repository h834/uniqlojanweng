package androidx.datastore.preferences.protobuf;

/* compiled from: Android.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Class<?> f3091a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f3092b;

    static {
        Class<?> cls;
        boolean z10;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f3091a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        if (cls2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        f3092b = z10;
    }

    public static boolean a() {
        if (f3091a != null && !f3092b) {
            return true;
        }
        return false;
    }
}
