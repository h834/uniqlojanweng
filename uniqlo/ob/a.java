package ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static Context f25767a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f25768b;

    public static synchronized boolean a(@NonNull Context context) {
        Boolean bool;
        synchronized (a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f25767a;
            if (context2 != null && (bool = f25768b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            f25768b = null;
            Boolean valueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            f25768b = valueOf;
            f25767a = applicationContext;
            return valueOf.booleanValue();
        }
    }
}
