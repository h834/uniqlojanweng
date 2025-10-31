package mb;

import android.app.Application;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static String f23154a;

    public static String a() {
        if (f23154a == null) {
            f23154a = Application.getProcessName();
        }
        return f23154a;
    }
}
