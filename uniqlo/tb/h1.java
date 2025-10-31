package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class h1 extends gb.a {
    public static final Parcelable.Creator<h1> CREATOR = new i1();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final boolean f31610a;

    public h1(@NonNull boolean z10) {
        Boolean valueOf = Boolean.valueOf(z10);
        com.google.android.gms.common.internal.r.j(valueOf);
        this.f31610a = valueOf.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h1) || this.f31610a != ((h1) obj).f31610a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f31610a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.a(parcel, 1, this.f31610a);
        gb.b.s(r10, parcel);
    }
}
