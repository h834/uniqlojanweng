package cb;

import a7.g;
import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.c;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class a extends com.google.android.gms.common.api.c<GoogleSignInOptions> {

    /* renamed from: a, reason: collision with root package name */
    public static int f7324a = 1;

    public a(@NonNull Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, wa.a.f34124b, googleSignInOptions, new c.a(new g(), Looper.getMainLooper()));
    }

    public final synchronized int a() {
        int i10;
        i10 = f7324a;
        if (i10 == 1) {
            Context applicationContext = getApplicationContext();
            fb.e eVar = fb.e.f13684d;
            int c10 = eVar.c(applicationContext, 12451000);
            if (c10 == 0) {
                i10 = 4;
                f7324a = 4;
            } else if (eVar.a(c10, applicationContext, null) == null && DynamiteModule.a(applicationContext, "com.google.android.gms.auth.api.fallback") != 0) {
                i10 = 3;
                f7324a = 3;
            } else {
                i10 = 2;
                f7324a = 2;
            }
        }
        return i10;
    }
}
