package vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public class a implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f33342a;

    /* renamed from: b, reason: collision with root package name */
    public final String f33343b;

    public a(IBinder iBinder, String str) {
        this.f33342a = iBinder;
        this.f33343b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f33342a;
    }

    public final void b(int i10, Parcel parcel) {
        try {
            this.f33342a.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
