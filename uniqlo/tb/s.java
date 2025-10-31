package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class s extends gb.a {

    @NonNull
    public static final Parcelable.Creator<s> CREATOR = new p0();

    /* renamed from: a, reason: collision with root package name */
    public final int f31640a;

    /* renamed from: b, reason: collision with root package name */
    public final short f31641b;

    /* renamed from: c, reason: collision with root package name */
    public final short f31642c;

    public s(int i10, short s10, short s11) {
        this.f31640a = i10;
        this.f31641b = s10;
        this.f31642c = s11;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f31640a != sVar.f31640a || this.f31641b != sVar.f31641b || this.f31642c != sVar.f31642c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f31640a), Short.valueOf(this.f31641b), Short.valueOf(this.f31642c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f31640a);
        parcel.writeInt(262146);
        parcel.writeInt(this.f31641b);
        parcel.writeInt(262147);
        parcel.writeInt(this.f31642c);
        gb.b.s(r10, parcel);
    }
}
