package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class z extends gb.a {
    public static final Parcelable.Creator<z> CREATOR = new a0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f31649a;

    public z(@NonNull String str) {
        com.google.android.gms.common.internal.r.j(str);
        this.f31649a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        return this.f31649a.equals(((z) obj).f31649a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31649a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f31649a, false);
        gb.b.s(r10, parcel);
    }
}
