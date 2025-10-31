package g6;

import android.util.Log;
import java.util.HashSet;

/* compiled from: Logger.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final b f14630a = new b();

    public static void a() {
        f14630a.getClass();
    }

    public static void b(String str) {
        f14630a.getClass();
        HashSet hashSet = b.f14629a;
        if (!hashSet.contains(str)) {
            Log.w("LOTTIE", str, null);
            hashSet.add(str);
        }
    }
}
