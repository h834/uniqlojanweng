package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
@Deprecated
/* loaded from: classes.dex */
public final class a extends gb.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new ub.c();

    /* renamed from: a, reason: collision with root package name */
    public final int f8870a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f8871b;

    /* renamed from: c, reason: collision with root package name */
    public final ProtocolVersion f8872c;

    /* renamed from: d, reason: collision with root package name */
    public final List f8873d;

    public a(int i10, String str, ArrayList arrayList, byte[] bArr) {
        this.f8870a = i10;
        this.f8871b = bArr;
        try {
            this.f8872c = ProtocolVersion.fromString(str);
            this.f8873d = arrayList;
        } catch (ProtocolVersion.UnsupportedProtocolException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final boolean equals(@NonNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!Arrays.equals(this.f8871b, aVar.f8871b) || !this.f8872c.equals(aVar.f8872c)) {
            return false;
        }
        List list = this.f8873d;
        List list2 = aVar.f8873d;
        if (list == null && list2 == null) {
            return true;
        }
        if (list != null && list2 != null && list.containsAll(list2) && list2.containsAll(list)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f8871b)), this.f8872c, this.f8873d});
    }

    @NonNull
    public final String toString() {
        String obj;
        String encodeToString;
        List list = this.f8873d;
        if (list == null) {
            obj = "null";
        } else {
            obj = list.toString();
        }
        Object[] objArr = new Object[3];
        byte[] bArr = this.f8871b;
        if (bArr == null) {
            encodeToString = null;
        } else {
            encodeToString = Base64.encodeToString(bArr, 0);
        }
        objArr[0] = encodeToString;
        objArr[1] = this.f8872c;
        objArr[2] = obj;
        return String.format("{keyHandle: %s, version: %s, transports: %s}", objArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f8870a);
        gb.b.d(parcel, 2, this.f8871b, false);
        gb.b.m(parcel, 3, this.f8872c.toString(), false);
        gb.b.q(parcel, 4, this.f8873d, false);
        gb.b.s(r10, parcel);
    }
}
