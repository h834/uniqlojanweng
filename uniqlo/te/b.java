package te;

import android.os.Bundle;
import android.util.Log;
import java.util.Locale;
import je.a;

/* compiled from: CrashlyticsAnalyticsListener.java */
/* loaded from: classes2.dex */
public final class b implements a.b {

    /* renamed from: a, reason: collision with root package name */
    public ve.b f31685a;

    /* renamed from: b, reason: collision with root package name */
    public ve.b f31686b;

    @Override // je.a.b
    public final void a(int i10, Bundle bundle) {
        ve.b bVar;
        String format = String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i10), bundle);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", format, null);
        }
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            if ("clx".equals(bundle2.getString("_o"))) {
                bVar = this.f31685a;
            } else {
                bVar = this.f31686b;
            }
            if (bVar != null) {
                bVar.a(bundle2, string);
            }
        }
    }
}
