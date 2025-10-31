package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class j extends gb.a {

    @NonNull
    public static final Parcelable.Creator<j> CREATOR = new j1();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f31611a;

    public j(@NonNull String str) {
        com.google.android.gms.common.internal.r.j(str);
        this.f31611a = str;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        return this.f31611a.equals(((j) obj).f31611a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31611a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 2, this.f31611a, false);
        gb.b.s(r10, parcel);
    }
}
