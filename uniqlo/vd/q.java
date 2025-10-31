package vd;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public abstract class q extends j implements r {
    public q() {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
    }

    @Override // vd.j
    public final boolean a(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 != 5) {
                        return false;
                    }
                    Bundle bundle = (Bundle) k.a(parcel, Bundle.CREATOR);
                    k.b(parcel);
                    b(bundle);
                    return true;
                }
                Bundle bundle2 = (Bundle) k.a(parcel, Bundle.CREATOR);
                k.b(parcel);
                d(bundle2);
                return true;
            }
            Bundle bundle3 = (Bundle) k.a(parcel, Bundle.CREATOR);
            k.b(parcel);
            c(bundle3);
            return true;
        }
        Bundle bundle4 = (Bundle) k.a(parcel, Bundle.CREATOR);
        k.b(parcel);
        e(bundle4);
        return true;
    }
}
