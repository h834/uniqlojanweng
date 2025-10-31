package ag;

import android.os.Bundle;
import je.a;
import lq.c;

/* compiled from: FiamAnalyticsConnectorListener.java */
/* loaded from: classes2.dex */
public final class n implements a.b {

    /* renamed from: a, reason: collision with root package name */
    public final bq.f<String> f931a;

    public n(c.b bVar) {
        this.f931a = bVar;
    }

    @Override // je.a.b
    public final void a(int i10, Bundle bundle) {
        if (i10 == 2) {
            this.f931a.c(bundle.getString("events"));
        }
    }
}
