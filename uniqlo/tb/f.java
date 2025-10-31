package tb;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class f extends h {

    @NonNull
    public static final Parcelable.Creator<f> CREATOR = new b1();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final com.google.android.gms.fido.fido2.api.common.d f31603a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final Uri f31604b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f31605c;

    public f(@NonNull com.google.android.gms.fido.fido2.api.common.d dVar, @NonNull Uri uri, byte[] bArr) {
        boolean z10;
        boolean z11;
        com.google.android.gms.common.internal.r.j(dVar);
        this.f31603a = dVar;
        com.google.android.gms.common.internal.r.j(uri);
        if (uri.getScheme() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.gms.common.internal.r.a("origin scheme must be non-empty", z10);
        if (uri.getAuthority() != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        com.google.android.gms.common.internal.r.a("origin authority must be non-empty", z11);
        this.f31604b = uri;
        com.google.android.gms.common.internal.r.a("clientDataHash must be 32 bytes long", bArr == null || bArr.length == 32);
        this.f31605c = bArr;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f31603a, fVar.f31603a) || !com.google.android.gms.common.internal.p.a(this.f31604b, fVar.f31604b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31603a, this.f31604b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 2, this.f31603a, i10, false);
        gb.b.l(parcel, 3, this.f31604b, i10, false);
        gb.b.d(parcel, 4, this.f31605c, false);
        gb.b.s(r10, parcel);
    }
}
