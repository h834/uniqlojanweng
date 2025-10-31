package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class o extends gb.a {

    @NonNull
    public static final Parcelable.Creator<o> CREATOR = new j0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final byte[] f31634a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f31635b;

    /* renamed from: c, reason: collision with root package name */
    public final String f31636c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final String f31637d;

    public o(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull byte[] bArr) {
        com.google.android.gms.common.internal.r.j(bArr);
        this.f31634a = bArr;
        com.google.android.gms.common.internal.r.j(str);
        this.f31635b = str;
        this.f31636c = str2;
        com.google.android.gms.common.internal.r.j(str3);
        this.f31637d = str3;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!Arrays.equals(this.f31634a, oVar.f31634a) || !com.google.android.gms.common.internal.p.a(this.f31635b, oVar.f31635b) || !com.google.android.gms.common.internal.p.a(this.f31636c, oVar.f31636c) || !com.google.android.gms.common.internal.p.a(this.f31637d, oVar.f31637d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31634a, this.f31635b, this.f31636c, this.f31637d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.d(parcel, 2, this.f31634a, false);
        gb.b.m(parcel, 3, this.f31635b, false);
        gb.b.m(parcel, 4, this.f31636c, false);
        gb.b.m(parcel, 5, this.f31637d, false);
        gb.b.s(r10, parcel);
    }
}
