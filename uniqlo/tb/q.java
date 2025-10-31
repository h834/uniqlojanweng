package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class q extends gb.a {

    @NonNull
    public static final Parcelable.Creator<q> CREATOR = new l0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final boolean f31638a;

    public q(@NonNull boolean z10) {
        this.f31638a = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q) || this.f31638a != ((q) obj).f31638a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f31638a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.a(parcel, 1, this.f31638a);
        gb.b.s(r10, parcel);
    }
}
