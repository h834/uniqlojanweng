package fb;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class d0 extends e0 {

    /* renamed from: e, reason: collision with root package name */
    public final Callable f13682e;

    public /* synthetic */ d0(n nVar) {
        super(false, null, null);
        this.f13682e = nVar;
    }

    @Override // fb.e0
    public final String a() {
        try {
            return (String) this.f13682e.call();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }
}
