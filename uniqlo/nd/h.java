package nd;

import android.content.Context;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class h implements od.c {

    /* renamed from: a, reason: collision with root package name */
    public final d6.b f24387a;

    public h(d6.b bVar) {
        this.f24387a = bVar;
    }

    @Override // od.c
    public final Object zza() {
        Context context = this.f24387a.f11746a;
        if (context != null) {
            return context;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
