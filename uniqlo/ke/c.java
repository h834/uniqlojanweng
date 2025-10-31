package ke;

import android.os.Bundle;
import mp.t;
import xd.x;
import yb.e3;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.1.2 */
/* loaded from: classes2.dex */
public final class c implements e3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f20843a;

    public c(d dVar) {
        this.f20843a = dVar;
    }

    @Override // yb.e3
    public final void a(String str, String str2, Bundle bundle, long j10) {
        d dVar = this.f20843a;
        if (!dVar.f20844a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        x<String> xVar = b.f20837a;
        String p10 = nd.d.p(str2, t.A0, t.f23589y0);
        if (p10 != null) {
            str2 = p10;
        }
        bundle2.putString("events", str2);
        dVar.f20845b.a(2, bundle2);
    }
}
