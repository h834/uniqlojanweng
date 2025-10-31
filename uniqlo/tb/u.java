package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class u extends gb.a {
    public static final Parcelable.Creator<u> CREATOR = new v();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final long f31645a;

    public u(@NonNull long j10) {
        Long valueOf = Long.valueOf(j10);
        com.google.android.gms.common.internal.r.j(valueOf);
        this.f31645a = valueOf.longValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u) || this.f31645a != ((u) obj).f31645a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f31645a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.j(parcel, 1, this.f31645a);
        gb.b.s(r10, parcel);
    }
}
