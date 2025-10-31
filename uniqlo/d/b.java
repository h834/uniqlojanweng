package d;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import d.a;

/* compiled from: ResultReceiver.java */
/* loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public d.a f11280a;

    /* compiled from: ResultReceiver.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public final b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* compiled from: ResultReceiver.java */
    /* renamed from: d.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class BinderC0154b extends a.AbstractBinderC0152a {
        public BinderC0154b() {
        }

        @Override // d.a
        public final void X(int i10, Bundle bundle) {
            b bVar = b.this;
            bVar.getClass();
            bVar.a(i10, bundle);
        }
    }

    public b(Parcel parcel) {
        d.a c0153a;
        IBinder readStrongBinder = parcel.readStrongBinder();
        int i10 = a.AbstractBinderC0152a.f11278a;
        if (readStrongBinder == null) {
            c0153a = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.os.IResultReceiver");
            if (queryLocalInterface != null && (queryLocalInterface instanceof d.a)) {
                c0153a = (d.a) queryLocalInterface;
            } else {
                c0153a = new a.AbstractBinderC0152a.C0153a(readStrongBinder);
            }
        }
        this.f11280a = c0153a;
    }

    public final void b(int i10, Bundle bundle) {
        d.a aVar = this.f11280a;
        if (aVar != null) {
            try {
                aVar.X(i10, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        synchronized (this) {
            if (this.f11280a == null) {
                this.f11280a = new BinderC0154b();
            }
            parcel.writeStrongBinder(this.f11280a.asBinder());
        }
    }

    public void a(int i10, Bundle bundle) {
    }
}
