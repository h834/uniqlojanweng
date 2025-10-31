package we;

import android.util.Log;

/* compiled from: DisabledBreadcrumbSource.java */
/* loaded from: classes2.dex */
public final class c implements b {
    @Override // we.b
    public final void b(a aVar) {
        boolean z10;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
        }
    }
}
