package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
@Deprecated
/* loaded from: classes.dex */
public final class b extends gb.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new ub.d();

    /* renamed from: a, reason: collision with root package name */
    public final int f8874a;

    /* renamed from: b, reason: collision with root package name */
    public final ProtocolVersion f8875b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f8876c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8877d;

    public b(int i10, String str, String str2, byte[] bArr) {
        this.f8874a = i10;
        try {
            this.f8875b = ProtocolVersion.fromString(str);
            this.f8876c = bArr;
            this.f8877d = str2;
        } catch (ProtocolVersion.UnsupportedProtocolException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final boolean equals(@NonNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!Arrays.equals(this.f8876c, bVar.f8876c) || this.f8875b != bVar.f8875b) {
            return false;
        }
        String str = bVar.f8877d;
        String str2 = this.f8877d;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((Arrays.hashCode(this.f8876c) + 31) * 31) + this.f8875b.hashCode();
        String str = this.f8877d;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return (hashCode2 * 31) + hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f8874a);
        gb.b.m(parcel, 2, this.f8875b.toString(), false);
        gb.b.d(parcel, 3, this.f8876c, false);
        gb.b.m(parcel, 4, this.f8877d, false);
        gb.b.s(r10, parcel);
    }
}
