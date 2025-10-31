package vb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.location.zzbo;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class h extends gb.a {

    @NonNull
    public static final Parcelable.Creator<h> CREATOR = new j0();

    /* renamed from: a, reason: collision with root package name */
    public final long f33287a;

    /* renamed from: b, reason: collision with root package name */
    public final int f33288b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f33289c;

    public h(int i10, long j10, boolean z10) {
        this.f33287a = j10;
        this.f33288b = i10;
        this.f33289c = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f33287a != hVar.f33287a || this.f33288b != hVar.f33288b || this.f33289c != hVar.f33289c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f33287a), Integer.valueOf(this.f33288b), Boolean.valueOf(this.f33289c)});
    }

    @NonNull
    public final String toString() {
        String str;
        StringBuilder o10 = a0.a.o("LastLocationRequest[");
        long j10 = this.f33287a;
        if (j10 != Long.MAX_VALUE) {
            o10.append("maxAge=");
            zzbo.zza(j10, o10);
        }
        int i10 = this.f33288b;
        if (i10 != 0) {
            o10.append(", ");
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    str = "GRANULARITY_COARSE";
                }
            } else {
                str = "GRANULARITY_PERMISSION_LEVEL";
            }
            o10.append(str);
        }
        if (this.f33289c) {
            o10.append(", bypass");
        }
        o10.append(']');
        return o10.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.j(parcel, 1, this.f33287a);
        gb.b.g(parcel, 2, this.f33288b);
        gb.b.a(parcel, 3, this.f33289c);
        gb.b.s(r10, parcel);
    }
}
