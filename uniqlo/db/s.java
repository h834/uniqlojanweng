package db;

import android.content.Context;
import android.os.Binder;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class s extends o {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11927a;

    public s(Context context) {
        this.f11927a = context;
    }

    public final void b() {
        if (mb.k.a(this.f11927a, Binder.getCallingUid())) {
        } else {
            throw new SecurityException(androidx.activity.b.c("Calling UID ", Binder.getCallingUid(), " is not Google Play services."));
        }
    }
}
