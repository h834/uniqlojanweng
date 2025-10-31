package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class w extends gb.a {
    public static final Parcelable.Creator<w> CREATOR = new x();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final boolean f31648a;

    public w(@NonNull boolean z10) {
        Boolean valueOf = Boolean.valueOf(z10);
        com.google.android.gms.common.internal.r.j(valueOf);
        this.f31648a = valueOf.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w) || this.f31648a != ((w) obj).f31648a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f31648a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.a(parcel, 1, this.f31648a);
        gb.b.s(r10, parcel);
    }
}
