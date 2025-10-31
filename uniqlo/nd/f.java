package nd;

import android.content.Context;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class f implements od.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24382a;

    /* renamed from: b, reason: collision with root package name */
    public final od.c f24383b;

    public /* synthetic */ f(h hVar, int i10) {
        this.f24382a = i10;
        this.f24383b = hVar;
    }

    @Override // od.c
    public final Object zza() {
        int i10 = this.f24382a;
        od.c cVar = this.f24383b;
        switch (i10) {
            case 0:
                Context context = ((h) cVar).f24387a.f11746a;
                if (context != null) {
                    return new e(context);
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
            default:
                Context context2 = ((h) cVar).f24387a.f11746a;
                if (context2 != null) {
                    return new n(context2);
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }
}
