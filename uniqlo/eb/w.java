package eb;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final class w extends v {
    public w(int i10, int i11, Bundle bundle) {
        super(i10, i11, bundle);
    }

    @Override // eb.v
    public final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        d(bundle2);
    }

    @Override // eb.v
    public final boolean b() {
        return false;
    }
}
