package vd;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class s extends a implements u {
    public s(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd.u
    public final void a(Bundle bundle, y yVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f33343b);
        int i10 = k.f33372a;
        obtain.writeInt(1);
        bundle.writeToParcel(obtain, 0);
        obtain.writeStrongBinder(yVar);
        b(3, obtain);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd.u
    public final void i(Bundle bundle, w wVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f33343b);
        int i10 = k.f33372a;
        obtain.writeInt(1);
        bundle.writeToParcel(obtain, 0);
        obtain.writeStrongBinder(wVar);
        b(2, obtain);
    }
}
