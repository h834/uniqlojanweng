package wb;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import java.util.Arrays;
import pb.a;

/* compiled from: com.google.android.gms:play-services-maps@@18.0.0 */
/* loaded from: classes.dex */
public final class b extends gb.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    public final int f34134a;

    /* renamed from: b, reason: collision with root package name */
    public final a f34135b;

    /* renamed from: c, reason: collision with root package name */
    public final Float f34136c;

    public b(int i10, IBinder iBinder, Float f10) {
        a aVar;
        boolean z10;
        boolean z11;
        boolean z12;
        if (iBinder == null) {
            aVar = null;
        } else {
            aVar = new a(a.AbstractBinderC0370a.b(iBinder));
        }
        if (f10 != null && f10.floatValue() > 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 == 3) {
            if (aVar != null && z10) {
                z12 = true;
            } else {
                z12 = false;
            }
            z11 = z12;
            i10 = 3;
        } else {
            z11 = true;
        }
        r.a(String.format("Invalid Cap: type=%s bitmapDescriptor=%s bitmapRefWidth=%s", Integer.valueOf(i10), aVar, f10), z11);
        this.f34134a = i10;
        this.f34135b = aVar;
        this.f34136c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f34134a == bVar.f34134a && p.a(this.f34135b, bVar.f34135b) && p.a(this.f34136c, bVar.f34136c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f34134a), this.f34135b, this.f34136c});
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("[Cap: type=");
        sb2.append(this.f34134a);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        IBinder asBinder;
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 2, this.f34134a);
        a aVar = this.f34135b;
        if (aVar == null) {
            asBinder = null;
        } else {
            asBinder = aVar.f34133a.asBinder();
        }
        gb.b.f(parcel, 3, asBinder);
        Float f10 = this.f34136c;
        if (f10 != null) {
            parcel.writeInt(262148);
            parcel.writeFloat(f10.floatValue());
        }
        gb.b.s(r10, parcel);
    }
}
