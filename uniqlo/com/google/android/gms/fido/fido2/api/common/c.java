package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import java.util.Arrays;
import tb.a1;
import tb.n0;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class c extends gb.a {

    @NonNull
    public static final Parcelable.Creator<c> CREATOR = new a1();

    /* renamed from: a, reason: collision with root package name */
    public final Attachment f8836a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f8837b;

    /* renamed from: c, reason: collision with root package name */
    public final n0 f8838c;

    /* renamed from: d, reason: collision with root package name */
    public final ResidentKeyRequirement f8839d;

    public c(String str, String str2, String str3, Boolean bool) {
        Attachment fromString;
        n0 zza;
        ResidentKeyRequirement residentKeyRequirement = null;
        if (str == null) {
            fromString = null;
        } else {
            try {
                fromString = Attachment.fromString(str);
            } catch (Attachment.UnsupportedAttachmentException | ResidentKeyRequirement.UnsupportedResidentKeyRequirementException | zzax e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        this.f8836a = fromString;
        this.f8837b = bool;
        if (str2 == null) {
            zza = null;
        } else {
            zza = n0.zza(str2);
        }
        this.f8838c = zza;
        if (str3 != null) {
            residentKeyRequirement = ResidentKeyRequirement.fromString(str3);
        }
        this.f8839d = residentKeyRequirement;
    }

    public final ResidentKeyRequirement X() {
        ResidentKeyRequirement residentKeyRequirement = this.f8839d;
        if (residentKeyRequirement == null) {
            Boolean bool = this.f8837b;
            if (bool == null || !bool.booleanValue()) {
                return null;
            }
            return ResidentKeyRequirement.RESIDENT_KEY_REQUIRED;
        }
        return residentKeyRequirement;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!p.a(this.f8836a, cVar.f8836a) || !p.a(this.f8837b, cVar.f8837b) || !p.a(this.f8838c, cVar.f8838c) || !p.a(X(), cVar.X())) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8836a, this.f8837b, this.f8838c, X()});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        String attachment;
        String n0Var;
        int r10 = gb.b.r(20293, parcel);
        String str = null;
        Attachment attachment2 = this.f8836a;
        if (attachment2 == null) {
            attachment = null;
        } else {
            attachment = attachment2.toString();
        }
        gb.b.m(parcel, 2, attachment, false);
        gb.b.b(parcel, 3, this.f8837b);
        n0 n0Var2 = this.f8838c;
        if (n0Var2 == null) {
            n0Var = null;
        } else {
            n0Var = n0Var2.toString();
        }
        gb.b.m(parcel, 4, n0Var, false);
        if (X() != null) {
            str = X().toString();
        }
        gb.b.m(parcel, 5, str, false);
        gb.b.s(r10, parcel);
    }
}
