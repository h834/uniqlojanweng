package ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f25770b = new c();

    /* renamed from: a, reason: collision with root package name */
    public b f25771a = null;

    @NonNull
    public static b a(@NonNull Context context) {
        b bVar;
        c cVar = f25770b;
        synchronized (cVar) {
            if (cVar.f25771a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                cVar.f25771a = new b(context);
            }
            bVar = cVar.f25771a;
        }
        return bVar;
    }
}
