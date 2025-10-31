package fb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.o0;
import com.google.android.gms.common.internal.o1;
import com.google.android.gms.common.internal.p1;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class b0 extends gb.a {
    public static final Parcelable.Creator<b0> CREATOR = new c0();

    /* renamed from: a, reason: collision with root package name */
    public final String f13672a;

    /* renamed from: b, reason: collision with root package name */
    public final s f13673b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13674c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13675d;

    public b0(String str, s sVar, boolean z10, boolean z11) {
        this.f13672a = str;
        this.f13673b = sVar;
        this.f13674c = z10;
        this.f13675d = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f13672a, false);
        s sVar = this.f13673b;
        if (sVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            sVar = null;
        }
        gb.b.f(parcel, 2, sVar);
        gb.b.a(parcel, 3, this.f13674c);
        gb.b.a(parcel, 4, this.f13675d);
        gb.b.s(r10, parcel);
    }

    public b0(String str, IBinder iBinder, boolean z10, boolean z11) {
        this.f13672a = str;
        t tVar = null;
        if (iBinder != null) {
            try {
                int i10 = p1.f8782a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                pb.a zzd = (queryLocalInterface instanceof o0 ? (o0) queryLocalInterface : new o1(iBinder)).zzd();
                byte[] bArr = zzd == null ? null : (byte[]) pb.b.c(zzd);
                if (bArr != null) {
                    tVar = new t(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e10) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e10);
            }
        }
        this.f13673b = tVar;
        this.f13674c = z10;
        this.f13675d = z11;
    }
}
