package vd;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public abstract class x extends j implements y {
    public x() {
        super("com.google.android.play.core.integrity.protocol.IRequestDialogCallback");
    }

    @Override // vd.j
    public final boolean a(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 2) {
            Bundle bundle = (Bundle) k.a(parcel, Bundle.CREATOR);
            k.b(parcel);
            b(bundle);
            return true;
        }
        return false;
    }
}
