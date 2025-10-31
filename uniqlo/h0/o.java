package h0;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public m f15034a;

    public void a(@NonNull Bundle bundle) {
        String c10 = c();
        if (c10 != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c10);
        }
    }

    public abstract void b(p pVar);

    public abstract String c();

    public final void g(m mVar) {
        if (this.f15034a != mVar) {
            this.f15034a = mVar;
            if (mVar != null) {
                mVar.e(this);
            }
        }
    }

    public void d() {
    }

    public void e() {
    }

    public void f() {
    }
}
