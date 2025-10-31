package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class n extends gb.a {

    @NonNull
    public static final Parcelable.Creator<n> CREATOR = new i0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f31631a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f31632b;

    /* renamed from: c, reason: collision with root package name */
    public final String f31633c;

    public n(@NonNull String str, @NonNull String str2, String str3) {
        com.google.android.gms.common.internal.r.j(str);
        this.f31631a = str;
        com.google.android.gms.common.internal.r.j(str2);
        this.f31632b = str2;
        this.f31633c = str3;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f31631a, nVar.f31631a) || !com.google.android.gms.common.internal.p.a(this.f31632b, nVar.f31632b) || !com.google.android.gms.common.internal.p.a(this.f31633c, nVar.f31633c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31631a, this.f31632b, this.f31633c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 2, this.f31631a, false);
        gb.b.m(parcel, 3, this.f31632b, false);
        gb.b.m(parcel, 4, this.f31633c, false);
        gb.b.s(r10, parcel);
    }
}
