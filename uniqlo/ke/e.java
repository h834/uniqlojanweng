package ke;

import android.os.Bundle;
import yb.e3;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.1.2 */
/* loaded from: classes2.dex */
public final class e implements e3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f20846a;

    public e(f fVar) {
        this.f20846a = fVar;
    }

    @Override // yb.e3
    public final void a(String str, String str2, Bundle bundle, long j10) {
        if (str != null && (!b.f20837a.contains(str2))) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("name", str2);
            bundle2.putLong("timestampInMillis", j10);
            bundle2.putBundle("params", bundle);
            this.f20846a.f20847a.a(3, bundle2);
        }
    }
}
