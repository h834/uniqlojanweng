package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import com.google.android.gms.internal.fido.zzbc;
import com.google.android.gms.internal.fido.zzh;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import tb.f0;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class PublicKeyCredentialDescriptor extends gb.a {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialDescriptor> CREATOR;

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final PublicKeyCredentialType f8828a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final byte[] f8829b;

    /* renamed from: c, reason: collision with root package name */
    public final List f8830c;

    /* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
    /* loaded from: classes.dex */
    public static class UnsupportedPubKeyCredDescriptorException extends Exception {
    }

    static {
        zzbc.zzk(zzh.zza, zzh.zzb);
        CREATOR = new f0();
    }

    public PublicKeyCredentialDescriptor(@NonNull String str, @NonNull byte[] bArr, ArrayList arrayList) {
        r.j(str);
        try {
            this.f8828a = PublicKeyCredentialType.fromString(str);
            r.j(bArr);
            this.f8829b = bArr;
            this.f8830c = arrayList;
        } catch (PublicKeyCredentialType.UnsupportedPublicKeyCredTypeException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof PublicKeyCredentialDescriptor)) {
            return false;
        }
        PublicKeyCredentialDescriptor publicKeyCredentialDescriptor = (PublicKeyCredentialDescriptor) obj;
        if (!this.f8828a.equals(publicKeyCredentialDescriptor.f8828a) || !Arrays.equals(this.f8829b, publicKeyCredentialDescriptor.f8829b)) {
            return false;
        }
        List list = this.f8830c;
        List list2 = publicKeyCredentialDescriptor.f8830c;
        if (list == null && list2 == null) {
            return true;
        }
        if (list == null || list2 == null || !list.containsAll(list2) || !list2.containsAll(list)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8828a, Integer.valueOf(Arrays.hashCode(this.f8829b)), this.f8830c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 2, this.f8828a.toString(), false);
        gb.b.d(parcel, 3, this.f8829b, false);
        gb.b.q(parcel, 4, this.f8830c, false);
        gb.b.s(r10, parcel);
    }
}
